package lab4parabola;

import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

/** Парабола y = a·x² + b·x + c. Неизменяемый класс (immutable). */
public final class Parabola {
    private final double a, b, c;

    public Parabola(double a, double b, double c) {
        this.a = a; this.b = b; this.c = c;
    }

    /** Фабричный метод: парабола по трём точкам (решение системы по правилу Крамера). */
    public static Parabola fromPoints(Point2D p1, Point2D p2, Point2D p3) {
        double x1 = p1.getX(), x2 = p2.getX(), x3 = p3.getX();
        double y1 = p1.getY(), y2 = p2.getY(), y3 = p3.getY();
        double den = (x1 - x2) * (x1 - x3) * (x2 - x3);
        if (Math.abs(den) < 1e-12)
            throw new IllegalArgumentException("У двух точек совпадают абсциссы — функцию y(x) построить нельзя.");
        double a = (x3 * (y2 - y1) + x2 * (y1 - y3) + x1 * (y3 - y2)) / den;
        double b = (x3 * x3 * (y1 - y2) + x2 * x2 * (y3 - y1) + x1 * x1 * (y2 - y3)) / den;
        double c = (x2 * x3 * (x2 - x3) * y1 + x3 * x1 * (x3 - x1) * y2 + x1 * x2 * (x1 - x2) * y3) / den;
        return new Parabola(a, b, c);
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }

    public double valueAt(double x) { return (a * x + b) * x + c; }

    public boolean isDegenerate() { return Math.abs(a) < 1e-9; }

    public Point2D.Double vertex() {
        double x = -b / (2 * a) + 0.0;   // +0.0 убирает «−0»
        return new Point2D.Double(x, valueAt(x));
    }

    public double discriminant() { return b * b - 4 * a * c; }

    public List<Point2D.Double> sample(double x0, double x1, int n) {
        List<Point2D.Double> pts = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            double x = x0 + (x1 - x0) * i / n;
            pts.add(new Point2D.Double(x, valueAt(x)));
        }
        return pts;
    }

    /** Путь в экранных координатах для текущей системы координат. */
    public Path2D.Double toScreenPath(CoordinateSystem cs, int widthPx) {
        Path2D.Double path = new Path2D.Double();
        boolean first = true;
        for (int px = 0; px <= widthPx; px++) {
            double y = valueAt(cs.worldX(px));
            double sy = Math.max(-1e5, Math.min(1e5, cs.screenY(y)));   // защита от гигантских значений
            if (first) { path.moveTo(px, sy); first = false; } else path.lineTo(px, sy);
        }
        return path;
    }

    @Override
    public String toString() {
        return String.format("y = %.3f·x² %s %.3f·x %s %.3f", a, b < 0 ? "−" : "+", Math.abs(b), c < 0 ? "−" : "+", Math.abs(c));
    }
}
