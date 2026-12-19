package lab2;

import java.awt.*;

public class Roof extends ShapeObject {
    private final int w, h;
    public Roof(double x, double y, int w, int h, Paint fill) {
        super(x, y, fill, Color.BLACK, 2f);
        this.w = w; this.h = h;
    }
    @Override protected Shape localShape() {
        return new Polygon(new int[]{-20, w / 2, w + 20}, new int[]{0, -h, 0}, 3);
    }
}
