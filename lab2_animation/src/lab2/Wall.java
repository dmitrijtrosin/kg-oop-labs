package lab2;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Wall extends ShapeObject {
    private final double w, h;
    public Wall(double x, double y, double w, double h, Paint fill) {
        super(x, y, fill, Color.BLACK, 2f);
        this.w = w; this.h = h;
    }
    @Override protected Shape localShape() { return new Rectangle2D.Double(0, 0, w, h); }
}
