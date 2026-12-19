package lab4parabola;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Базовая панель с координатной плоскостью: колесо — масштаб, перетаскивание ПКМ/СКМ — сдвиг.
 * Шаблонный метод paintComponent: сетка → drawContent() наследника.
 */
public abstract class PlotPanel extends JPanel {
    protected final CoordinateSystem cs = new CoordinateSystem();
    private boolean initialized;
    private int lastX, lastY;

    protected PlotPanel() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(760, 560));

        MouseAdapter ma = new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) { lastX = e.getX(); lastY = e.getY(); }
            @Override public void mouseDragged(MouseEvent e) {
                if (!SwingUtilities.isLeftMouseButton(e) || allowLeftPan()) {
                    cs.panBy(e.getX() - lastX, e.getY() - lastY);
                    repaint();
                }
                lastX = e.getX(); lastY = e.getY();
            }
            @Override public void mouseWheelMoved(MouseWheelEvent e) {
                zoomAt(e.getWheelRotation() < 0 ? 1.15 : 1 / 1.15, e.getX(), e.getY());
            }
        };
        addMouseListener(ma);
        addMouseMotionListener(ma);
        addMouseWheelListener(ma);
    }

    /** Разрешён ли сдвиг левой кнопкой (в панели с кликами по точкам — нет). */
    protected boolean allowLeftPan() { return true; }

    public void zoomAt(double f, double sx, double sy) { cs.zoomAt(f, sx, sy); repaint(); }
    public void zoomCenter(double f) { zoomAt(f, getWidth() / 2.0, getHeight() / 2.0); }
    public void resetView() { cs.reset(getWidth(), getHeight()); repaint(); }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        if (!initialized && getWidth() > 0) { cs.reset(getWidth(), getHeight()); initialized = true; }
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        cs.drawGridAndAxes(g, getWidth(), getHeight());
        drawContent(g);
        g.dispose();
    }

    protected abstract void drawContent(Graphics2D g);
}
