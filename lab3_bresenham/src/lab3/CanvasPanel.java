package lab3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Панель, показывающая «виртуальные» пиксели (каждый — квадрат CELL×CELL).
 * Управление: мышь — выбор/перетаскивание/колесо; клавиатура — стрелки, +/-, спец. клавиши фигуры.
 */
public class CanvasPanel extends JPanel {
    private static final int CELL = 5;
    private final List<RasterShape> shapes = new ArrayList<>();
    private RasterShape selected;
    private boolean dragging;

    public CanvasPanel() {
        setPreferredSize(new Dimension(900, 640));
        setBackground(Color.WHITE);
        setFocusable(true);

        shapes.add(new BresenhamLine(40, 30, 28, new Color(200, 30, 30)));
        shapes.add(new BresenhamArc(90, 70, 25, new Color(30, 110, 30)));
        shapes.add(new BresenhamEllipse(140, 95, 30, new Color(30, 30, 200)));
        selected = shapes.get(0);

        MouseAdapter ma = new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) {
                requestFocusInWindow();
                int vx = e.getX() / CELL, vy = e.getY() / CELL;
                RasterShape best = null; double bd = 8;
                for (RasterShape s : shapes) {
                    double d = s.distanceTo(vx, vy);
                    if (d < bd) { bd = d; best = s; }
                }
                if (best != null) selected = best;
                dragging = best != null;
                repaint();
            }
            @Override public void mouseDragged(MouseEvent e) {
                if (dragging && selected != null) {
                    selected.setCenter(e.getX() / CELL, e.getY() / CELL);
                    repaint();
                }
            }
            @Override public void mouseReleased(MouseEvent e) { dragging = false; }
            @Override public void mouseWheelMoved(MouseWheelEvent e) {
                if (selected != null) { selected.resizeBy(-e.getWheelRotation() * 2); repaint(); }
            }
        };
        addMouseListener(ma);
        addMouseMotionListener(ma);
        addMouseWheelListener(ma);

        addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (selected == null) return;
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> selected.moveBy(-1, 0);
                    case KeyEvent.VK_RIGHT -> selected.moveBy(1, 0);
                    case KeyEvent.VK_UP -> selected.moveBy(0, -1);
                    case KeyEvent.VK_DOWN -> selected.moveBy(0, 1);
                    case KeyEvent.VK_EQUALS, KeyEvent.VK_PLUS, KeyEvent.VK_ADD -> selected.resizeBy(2);
                    case KeyEvent.VK_MINUS, KeyEvent.VK_SUBTRACT -> selected.resizeBy(-2);
                    case KeyEvent.VK_1 -> selected = shapes.get(0);
                    case KeyEvent.VK_2 -> selected = shapes.get(1);
                    case KeyEvent.VK_3 -> selected = shapes.get(2);
                    default -> {
                        // клавиши фигуры работают независимо от раскладки (Q/E/A/D)
                        char c = Character.toLowerCase((char) e.getKeyCode());
                        selected.handleKey(c);
                    }
                }
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0;
        g.setColor(new Color(235, 235, 235));                     // сетка
        for (int x = 0; x < getWidth(); x += CELL * 10) g.drawLine(x, 0, x, getHeight());
        for (int y = 0; y < getHeight(); y += CELL * 10) g.drawLine(0, y, getWidth(), y);

        for (RasterShape s : shapes) {
            g.setColor(s.getColor());
            for (Point p : s.rasterize()) g.fillRect(p.x * CELL, p.y * CELL, CELL - 1, CELL - 1);
        }
        if (selected != null) {                                    // маркер центра выбранной
            g.setColor(Color.ORANGE);
            g.drawOval(selected.getCx() * CELL - 6, selected.getCy() * CELL - 6, 12 + CELL, 12 + CELL);
        }
        drawHelp(g);
    }

    private void drawHelp(Graphics2D g) {
        g.setFont(new Font("SansSerif", Font.PLAIN, 13));
        g.setColor(new Color(0, 0, 0, 170));
        g.fillRect(0, getHeight() - 62, getWidth(), 62);
        g.setColor(Color.WHITE);
        g.drawString("Выбрана: " + (selected == null ? "—" : selected.getName() + " (" + selected.extraHelp() + ")"), 10, getHeight() - 44);
        g.drawString("Мышь: клик — выбрать, перетаскивание — переместить, колесо — размер.", 10, getHeight() - 26);
        g.drawString("Клавиатура: 1/2/3 — выбор, стрелки — сдвиг, +/- — размер.", 10, getHeight() - 8);
    }
}
