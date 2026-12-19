package lab2;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Road extends ShapeObject {
    private final double w, h;
    public Road(double x, double y, double w, double h) {
        super(x, y, new Color(70, 70, 75), null, 1f);
        this.w = w; this.h = h;
    }
    @Override protected Shape localShape() { return new Rectangle2D.Double(0, 0, w, h); }

    @Override
    protected void strokeShape(Graphics2D g) { }

    @Override
    protected void fillShape(Graphics2D g) {
        super.fillShape(g);
        g.setColor(Color.WHITE);                       // разметка
        for (double x = 0; x < w; x += 70) g.fillRect((int) (getX() + x), (int) (getY() + h / 2 - 2), 40, 4);
    }
}
