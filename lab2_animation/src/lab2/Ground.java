package lab2;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Ground extends ShapeObject {
    private final double w, h;
    public Ground(double x, double y, double w, double h) {
        super(x, y, Brushes.gradient(0, (int) y, new Color(90, 190, 70), 0, (int) (y + h), new Color(30, 110, 30)),
              null, 1f);
        this.w = w; this.h = h;
    }
    @Override protected Shape localShape() { return new Rectangle2D.Double(0, 0, w, h); }
}
