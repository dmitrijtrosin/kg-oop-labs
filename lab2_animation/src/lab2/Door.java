package lab2;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Door extends ShapeObject {
    private final double w, h;
    public Door(double x, double y, double w, double h) {
        super(x, y, Brushes.hatch(Brushes.Pattern.HORIZONTAL, new Color(60, 30, 10), new Color(140, 85, 40)),
              Color.BLACK, 2f);
        this.w = w; this.h = h;
    }
    @Override protected Shape localShape() { return new Rectangle2D.Double(0, 0, w, h); }

    @Override
    protected void strokeShape(Graphics2D g) {
        super.strokeShape(g);
        g.setColor(Color.YELLOW);          // дверная ручка
        g.fillOval((int) (getX() + w - 14), (int) (getY() + h / 2), 7, 7);
    }
}
