package lab1;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class Sun extends ShapeObject {
    private final double r;
    /** Поворот лучей (рад.). Доступен наследникам для анимации. */
    protected double rayPhase = 0;
    public Sun(double x, double y, double r) {
        super(x, y, new Color(255, 215, 0), new Color(255, 140, 0), 3f);
        this.r = r;
    }
    @Override protected Shape localShape() { return new Ellipse2D.Double(-r, -r, 2 * r, 2 * r); }

    @Override
    protected void strokeShape(Graphics2D g) {
        super.strokeShape(g);
        // лучи
        for (int i = 0; i < 12; i++) {
            double a = Math.toRadians(i * 30) + rayPhase;
            g.drawLine((int) (getX() + Math.cos(a) * (r + 6)), (int) (getY() + Math.sin(a) * (r + 6)),
                       (int) (getX() + Math.cos(a) * (r + 22)), (int) (getY() + Math.sin(a) * (r + 22)));
        }
    }
}
