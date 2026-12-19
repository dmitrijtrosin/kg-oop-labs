package lab1;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Fence extends ShapeObject {
    private final int count;
    public Fence(double x, double y, int count) {
        super(x, y, Brushes.hatch(Brushes.Pattern.CROSS, new Color(120, 90, 50), new Color(235, 215, 170)),
              new Color(90, 60, 30), 2f);
        this.count = count;
    }
    @Override protected Shape localShape() {
        java.awt.geom.Path2D.Double p = new java.awt.geom.Path2D.Double();
        for (int i = 0; i < count; i++) p.append(new Rectangle2D.Double(i * 22, 0, 14, 50), false);
        p.append(new Rectangle2D.Double(0, 12, count * 22 - 8, 7), false);
        p.append(new Rectangle2D.Double(0, 32, count * 22 - 8, 7), false);
        return p;
    }
}
