package lab2;

import java.awt.*;
import java.awt.geom.*;

/** Машинка: корпус (составной Path2D), вращающиеся колёса. Положение (x, y) — центр нижней кромки корпуса. */
public class Car extends ShapeObject implements Animatable {
    private final double speed;
    private final double worldWidth;
    private double wheelAngle = 0;

    public Car(double x, double y, double speed, double worldWidth) {
        super(x, y, Brushes.gradient(0, 0, new Color(230, 40, 40), 0, 40, new Color(130, 10, 10)),
              Color.BLACK, 2f);
        this.speed = speed;
        this.worldWidth = worldWidth;
    }

    @Override
    protected Shape localShape() {
        Path2D.Double p = new Path2D.Double();
        p.append(new RoundRectangle2D.Double(0, -28, 130, 28, 12, 12), false);
        p.append(new Polygon(new int[]{25, 45, 90, 110}, new int[]{-28, -52, -52, -28}, 4), false);
        return p;
    }

    @Override
    protected void strokeShape(Graphics2D g) {
        super.strokeShape(g);
        g.setPaint(new Color(190, 230, 255));            // окна
        Polygon w = new Polygon(new int[]{40, 52, 70, 70, 33}, new int[]{-30, -48, -48, -30, -30}, 5);
        Polygon w2 = new Polygon(new int[]{76, 76, 90, 102}, new int[]{-48, -30, -30, -30}, 4);
        for (Polygon pg : new Polygon[]{w, w2}) {
            AffineTransform t = AffineTransform.getTranslateInstance(getX(), getY());
            g.fill(t.createTransformedShape(pg));
        }
        drawWheel(g, getX() + 28, getY());
        drawWheel(g, getX() + 102, getY());
    }

    private void drawWheel(Graphics2D g, double cx, double cy) {
        double r = 13;
        g.setColor(Color.DARK_GRAY);
        g.fill(new Ellipse2D.Double(cx - r, cy - r + 3, 2 * r, 2 * r));
        g.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i < 4; i++) {                    // спицы вращаются
            double a = wheelAngle + i * Math.PI / 2;
            g.draw(new Line2D.Double(cx, cy + 3, cx + Math.cos(a) * (r - 2), cy + 3 + Math.sin(a) * (r - 2)));
        }
        g.setColor(Color.BLACK);
        g.draw(new Ellipse2D.Double(cx - r, cy - r + 3, 2 * r, 2 * r));
    }

    @Override
    public void update(double dt) {
        double nx = getX() + speed * dt;
        if (nx > worldWidth) nx = -140;
        setPosition(nx, getY());
        wheelAngle += speed * dt / 13.0;
    }
}
