package lab4bezier;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

/** Параметрическая кривая P(t), t ∈ [0, 1]. */
public interface Curve {
    Point2D.Double pointAt(double t);

    /** Равномерная выборка точек кривой. */
    default List<Point2D.Double> sample(int segments) {
        List<Point2D.Double> pts = new ArrayList<>(segments + 1);
        for (int i = 0; i <= segments; i++) pts.add(pointAt(i / (double) segments));
        return pts;
    }
}
