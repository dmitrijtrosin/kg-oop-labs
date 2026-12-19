package lab1;

import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

public class Cloud extends ShapeObject {
    public Cloud(double x, double y) {
        super(x, y, new Color(245, 245, 255), new Color(150, 170, 200), 2f);
    }
    @Override protected Shape localShape() {
        Area a = new Area(new Ellipse2D.Double(0, 15, 60, 35));
        a.add(new Area(new Ellipse2D.Double(25, 0, 55, 45)));
        a.add(new Area(new Ellipse2D.Double(55, 15, 60, 35)));
        return a;
    }
}
