package lab4parabola;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

/** Задание 2: парабола через три точки, заданные кликом мыши (точки можно перетаскивать). */
public class ThreePointPanel extends JPanel {
    private final List<Point2D.Double> points = new ArrayList<>();   // в мировых координатах
    private Parabola parabola;
    private String error;
    private int dragIndex = -1;
    private final JLabel info = new JLabel(" ");
    private final Plot plot = new Plot();

    public ThreePointPanel() {
        setLayout(new BorderLayout());
        add(plot, BorderLayout.CENTER);

        JButton clear = new JButton("Очистить точки");
        clear.addActionListener(e -> { points.clear(); recompute(); });
        JButton reset = new JButton("Сброс вида");
        reset.addActionListener(e -> plot.resetView());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(clear); top.add(reset);
        top.add(new JLabel("ЛКМ — поставить/перетащить точку (нужно 3), ПКМ — сдвиг, колесо — масштаб"));
        add(top, BorderLayout.NORTH);
        add(info, BorderLayout.SOUTH);
        info.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        recompute();
    }

    private void recompute() {
        parabola = null; error = null;
        if (points.size() == 3) {
            try { parabola = Parabola.fromPoints(points.get(0), points.get(1), points.get(2)); }
            catch (IllegalArgumentException ex) { error = ex.getMessage(); }
        }
        if (error != null) info.setText("<html><font color='red'>" + error + "</font></html>");
        else if (parabola != null) info.setText(parabola + (parabola.isDegenerate() ? " — точки на одной прямой" : ""));
        else info.setText("Поставьте точек: " + (3 - points.size()));
        plot.repaint();
    }

    private class Plot extends PlotPanel {
        Plot() {
            MouseAdapter ma = new MouseAdapter() {
                @Override public void mousePressed(MouseEvent e) {
                    if (!SwingUtilities.isLeftMouseButton(e)) return;
                    dragIndex = hit(e.getX(), e.getY());
                    if (dragIndex < 0 && points.size() < 3) {
                        points.add(cs.toWorld(e.getX(), e.getY()));
                        dragIndex = points.size() - 1;
                        recompute();
                    }
                }
                @Override public void mouseDragged(MouseEvent e) {
                    if (dragIndex >= 0 && SwingUtilities.isLeftMouseButton(e)) {
                        points.set(dragIndex, cs.toWorld(e.getX(), e.getY()));
                        recompute();
                    }
                }
                @Override public void mouseReleased(MouseEvent e) { dragIndex = -1; }
            };
            addMouseListener(ma);
            addMouseMotionListener(ma);
        }

        private int hit(int sx, int sy) {
            for (int i = 0; i < points.size(); i++)
                if (cs.toScreen(points.get(i)).distance(sx, sy) < 10) return i;
            return -1;
        }

        @Override protected boolean allowLeftPan() { return false; }

        @Override protected void drawContent(Graphics2D g) {
            if (parabola != null) {
                g.setColor(new Color(200, 30, 30));
                g.setStroke(new BasicStroke(2.5f));
                g.draw(parabola.toScreenPath(cs, getWidth()));
            }
            g.setFont(new Font("SansSerif", Font.BOLD, 12));
            for (int i = 0; i < points.size(); i++) {
                Point2D.Double s = cs.toScreen(points.get(i));
                g.setColor(new Color(30, 90, 200));
                g.fillOval((int) s.x - 6, (int) s.y - 6, 12, 12);
                g.setColor(Color.BLACK);
                g.drawString(String.format("P%d(%.2f; %.2f)", i + 1, points.get(i).x, points.get(i).y), (int) s.x + 9, (int) s.y - 8);
            }
        }
    }
}
