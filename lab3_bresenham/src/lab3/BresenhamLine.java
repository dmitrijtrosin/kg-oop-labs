package lab3;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

/** Отрезок: задаётся центром, длиной (size = половина длины) и углом наклона. */
public class BresenhamLine extends RasterShape {
    private double angle = Math.toRadians(30);

    public BresenhamLine(int cx, int cy, int half, Color color) {
        super("Отрезок", cx, cy, half, color);
    }

    private Point end(int sign) {
        return new Point((int) Math.round(getCx() + sign * getSize() * Math.cos(angle)),
                         (int) Math.round(getCy() - sign * getSize() * Math.sin(angle)));
    }

    @Override
    public List<Point> rasterize() {
        Point a = end(-1), b = end(1);
        return line(a.x, a.y, b.x, b.y);
    }

    /** Классический алгоритм Брезенхейма для всех октантов. */
    public static List<Point> line(int x0, int y0, int x1, int y1) {
        List<Point> pts = new ArrayList<>();
        int dx = Math.abs(x1 - x0), dy = Math.abs(y1 - y0);
        int sx = x0 < x1 ? 1 : -1, sy = y0 < y1 ? 1 : -1;
        int err = dx - dy;
        while (true) {
            pts.add(new Point(x0, y0));
            if (x0 == x1 && y0 == y1) break;
            int e2 = 2 * err;
            if (e2 > -dy) { err -= dy; x0 += sx; }
            if (e2 < dx)  { err += dx; y0 += sy; }
        }
        return pts;
    }

    @Override
    public double distanceTo(int px, int py) {
        Point a = end(-1), b = end(1);
        double dx = b.x - a.x, dy = b.y - a.y;
        double len2 = dx * dx + dy * dy;
        double t = len2 == 0 ? 0 : Math.max(0, Math.min(1, ((px - a.x) * dx + (py - a.y) * dy) / len2));
        return Math.hypot(px - (a.x + t * dx), py - (a.y + t * dy));
    }

    @Override public boolean handleKey(char key) {
        if (key == 'q') { angle += Math.toRadians(5); return true; }
        if (key == 'e') { angle -= Math.toRadians(5); return true; }
        return false;
    }

    @Override public String extraHelp() { return "Q/E — поворот"; }
}
