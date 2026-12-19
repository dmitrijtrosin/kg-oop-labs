package lab4bezier;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Кривая Безье степени n-1 по n опорным точкам. Точка кривой считается
 * алгоритмом де Кастельжо (устойчивее, чем прямое суммирование полиномов Бернштейна).
 */
public class BezierCurve implements Curve {
    private final List<Point2D.Double> controlPoints = new ArrayList<>();

    public void addPoint(double x, double y) { controlPoints.add(new Point2D.Double(x, y)); }
    public void removePoint(int index) { controlPoints.remove(index); }
    public int size() { return controlPoints.size(); }
    public Point2D.Double getPoint(int i) { return controlPoints.get(i); }
    public List<Point2D.Double> getControlPoints() { return Collections.unmodifiableList(controlPoints); }
    public void movePoint(int i, double x, double y) { controlPoints.get(i).setLocation(x, y); }
    public int degree() { return controlPoints.size() - 1; }

    @Override
    public Point2D.Double pointAt(double t) {
        int n = controlPoints.size();
        if (n == 0) return new Point2D.Double();
        double[] xs = new double[n], ys = new double[n];
        for (int i = 0; i < n; i++) { xs[i] = controlPoints.get(i).x; ys[i] = controlPoints.get(i).y; }
        for (int level = 1; level < n; level++) {
            for (int i = 0; i < n - level; i++) {
                xs[i] = (1 - t) * xs[i] + t * xs[i + 1];
                ys[i] = (1 - t) * ys[i] + t * ys[i + 1];
            }
        }
        return new Point2D.Double(xs[0], ys[0]);
    }
}
