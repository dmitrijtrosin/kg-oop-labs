package lab2;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Window extends ShapeObject {
    private final double size;
    public Window(double x, double y, double size) {
        super(x, y, Brushes.gradient(0, 0, new Color(170, 220, 255), 0, 120, new Color(60, 120, 200)),
              new Color(90, 50, 20), 4f);
        this.size = size;
    }
    @Override protected Shape localShape() { return new Rectangle2D.Double(0, 0, size, size); }

    @Override
    protected void strokeShape(Graphics2D g) {
        super.strokeShape(g);
        // переплёт окна
        g.drawLine((int) (getX() + size / 2), (int) getY(), (int) (getX() + size / 2), (int) (getY() + size));
        g.drawLine((int) getX(), (int) (getY() + size / 2), (int) (getX() + size), (int) (getY() + size / 2));
    }
}
