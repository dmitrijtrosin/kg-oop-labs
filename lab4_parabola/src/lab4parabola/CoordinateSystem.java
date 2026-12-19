package lab4parabola;

import java.awt.*;
import java.awt.geom.Point2D;

/** Преобразование «мир ↔ экран» + отрисовка сетки и осей. Ось Y мира направлена вверх. */
public class CoordinateSystem {
    private double scale = 40;          // пикселей на единицу
    private double originX, originY;    // экранные координаты точки (0,0)

    public double getScale() { return scale; }
    public void setOrigin(double x, double y) { originX = x; originY = y; }

    public double screenX(double wx) { return originX + wx * scale; }
    public double screenY(double wy) { return originY - wy * scale; }
    public double worldX(double sx) { return (sx - originX) / scale; }
    public double worldY(double sy) { return (originY - sy) / scale; }

    public Point2D.Double toScreen(Point2D p) { return new Point2D.Double(screenX(p.getX()), screenY(p.getY())); }
    public Point2D.Double toWorld(double sx, double sy) { return new Point2D.Double(worldX(sx), worldY(sy)); }

    public void panBy(double dx, double dy) { originX += dx; originY += dy; }

    /** Масштабирование с сохранением точки под курсором. */
    public void zoomAt(double factor, double sx, double sy) {
        double newScale = Math.max(2, Math.min(2000, scale * factor));
        double wx = worldX(sx), wy = worldY(sy);
        scale = newScale;
        originX = sx - wx * scale;
        originY = sy + wy * scale;
    }

    public void reset(int w, int h) {
        scale = 40;
        originX = w / 2.0;
        originY = h / 2.0;
    }

    private double niceStep() {
        double raw = 50 / scale;                         // хотим шаг сетки ≈ 50 px
        double pow = Math.pow(10, Math.floor(Math.log10(raw)));
        double m = raw / pow;
        double nice = m < 1.5 ? 1 : m < 3.5 ? 2 : m < 7.5 ? 5 : 10;
        return nice * pow;
    }

    public void drawGridAndAxes(Graphics2D g, int w, int h) {
        double step = niceStep();
        g.setFont(new Font("SansSerif", Font.PLAIN, 11));
        double x0 = Math.floor(worldX(0) / step) * step, x1 = worldX(w);
        double y1 = Math.floor(worldY(h) / step) * step, y0 = worldY(0);
        g.setStroke(new BasicStroke(1f));
        for (double x = x0; x <= x1; x += step) {
            int sx = (int) Math.round(screenX(x));
            g.setColor(new Color(230, 230, 230));
            g.drawLine(sx, 0, sx, h);
            if (Math.abs(x) > step / 2) { g.setColor(Color.GRAY); g.drawString(fmt(x), sx + 2, (int) clamp(screenY(0) + 14, 12, h - 4)); }
        }
        for (double y = y1; y <= y0; y += step) {
            int sy = (int) Math.round(screenY(y));
            g.setColor(new Color(230, 230, 230));
            g.drawLine(0, sy, w, sy);
            if (Math.abs(y) > step / 2) { g.setColor(Color.GRAY); g.drawString(fmt(y), (int) clamp(screenX(0) + 4, 2, w - 40), sy - 2); }
        }
        g.setColor(Color.BLACK);                         // оси
        g.setStroke(new BasicStroke(2f));
        g.drawLine(0, (int) screenY(0), w, (int) screenY(0));
        g.drawLine((int) screenX(0), 0, (int) screenX(0), h);
        g.drawString("x", w - 12, (int) clamp(screenY(0) - 6, 12, h));
        g.drawString("y", (int) clamp(screenX(0) + 6, 0, w - 10), 12);
    }

    private static double clamp(double v, double lo, double hi) { return Math.max(lo, Math.min(hi, v)); }

    private static String fmt(double v) {
        return Math.abs(v - Math.rint(v)) < 1e-9 ? String.valueOf((long) Math.rint(v)) : String.format("%.2g", v);
    }
}
