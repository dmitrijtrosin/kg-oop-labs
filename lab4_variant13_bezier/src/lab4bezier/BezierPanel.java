package lab4bezier;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.util.List;

/**
 * Левая кнопка: перетащить точку / добавить новую (клик по пустому месту).
 * Правая кнопка: удалить точку (минимум 2 остаётся).
 */
public class BezierPanel extends JPanel {
    private static final int MAX_POINTS = 12;
    private static final int HIT_RADIUS = 10;

    private final BezierCurve curve = new BezierCurve();
    private int dragIndex = -1;
    private boolean showPolygon = true;
    private boolean showPoints = true;

    public BezierPanel() {
        setPreferredSize(new Dimension(900, 600));
        setBackground(Color.WHITE);
        resetPoints();

        MouseAdapter ma = new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) {
                int idx = findPoint(e.getX(), e.getY());
                if (SwingUtilities.isRightMouseButton(e)) {
                    if (idx >= 0 && curve.size() > 2) { curve.removePoint(idx); repaint(); }
                    return;
                }
                if (idx >= 0) dragIndex = idx;
                else if (curve.size() < MAX_POINTS) {
                    curve.addPoint(e.getX(), e.getY());
                    dragIndex = curve.size() - 1;
                }
                repaint();
            }
            @Override public void mouseDragged(MouseEvent e) {
                if (dragIndex >= 0) { curve.movePoint(dragIndex, e.getX(), e.getY()); repaint(); }
            }
            @Override public void mouseReleased(MouseEvent e) { dragIndex = -1; }
        };
        addMouseListener(ma);
        addMouseMotionListener(ma);
    }

    public final void resetPoints() {
        while (curve.size() > 0) curve.removePoint(0);
        curve.addPoint(100, 450);
        curve.addPoint(200, 120);
        curve.addPoint(450, 100);
        curve.addPoint(600, 450);
        curve.addPoint(780, 200);
        repaint();
    }

    public void setShowPolygon(boolean v) { showPolygon = v; repaint(); }
    public void setShowPoints(boolean v) { showPoints = v; repaint(); }

    private int findPoint(int x, int y) {
        for (int i = curve.size() - 1; i >= 0; i--) {
            Point2D.Double p = curve.getPoint(i);
            if (p.distance(x, y) <= HIT_RADIUS) return i;
        }
        return -1;
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (showPolygon && curve.size() > 1) {
            g.setColor(new Color(150, 150, 150));
            g.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[]{6f, 6f}, 0f));
            List<Point2D.Double> cp = curve.getControlPoints();
            for (int i = 0; i + 1 < cp.size(); i++)
                g.drawLine((int) cp.get(i).x, (int) cp.get(i).y, (int) cp.get(i + 1).x, (int) cp.get(i + 1).y);
        }

        if (curve.size() > 1) {
            Path2D.Double path = new Path2D.Double();
            List<Point2D.Double> pts = curve.sample(300);
            path.moveTo(pts.get(0).x, pts.get(0).y);
            for (Point2D.Double p : pts) path.lineTo(p.x, p.y);
            g.setColor(new Color(200, 30, 30));
            g.setStroke(new BasicStroke(3f));
            g.draw(path);
        }

        if (showPoints) {
            g.setStroke(new BasicStroke(1.5f));
            g.setFont(new Font("SansSerif", Font.BOLD, 12));
            for (int i = 0; i < curve.size(); i++) {
                Point2D.Double p = curve.getPoint(i);
                g.setColor(i == dragIndex ? Color.ORANGE : new Color(30, 90, 200));
                g.fillOval((int) p.x - 6, (int) p.y - 6, 12, 12);
                g.setColor(Color.BLACK);
                g.drawString("P" + i, (int) p.x + 9, (int) p.y - 8);
            }
        }

        g.setColor(Color.DARK_GRAY);
        g.setFont(new Font("SansSerif", Font.PLAIN, 13));
        g.drawString("Точек: " + curve.size() + ", степень кривой Безье: " + curve.degree(), 10, 20);
        g.drawString("ЛКМ — перетащить / добавить точку, ПКМ — удалить точку", 10, getHeight() - 10);
        g.dispose();
    }
}
