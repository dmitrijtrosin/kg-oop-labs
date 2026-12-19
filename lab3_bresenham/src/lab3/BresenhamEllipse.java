package lab3;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

/** Эллипс: size — большая полуось a, вторая полуось b = a * ratio. */
public class BresenhamEllipse extends RasterShape {
    private double ratio = 0.6;

    public BresenhamEllipse(int cx, int cy, int a, Color color) {
        super("Эллипс", cx, cy, a, color);
    }

    private int b() { return Math.max(1, (int) Math.round(getSize() * ratio)); }

    @Override
    public List<Point> rasterize() {
        List<Point> res = new ArrayList<>();
        long a = getSize(), b = b();
        long a2 = a * a, b2 = b * b;
        long x = 0, y = b;
        long dx = 0, dy = 2 * a2 * y;
        // область 1
        long d1 = b2 - a2 * b + a2 / 4;
        while (dx < dy) {
            plot4(res, x, y);
            if (d1 < 0) { x++; dx += 2 * b2; d1 += dx + b2; }
            else { x++; y--; dx += 2 * b2; dy -= 2 * a2; d1 += dx - dy + b2; }
        }
        // область 2
        long d2 = b2 * (2 * x + 1) * (2 * x + 1) / 4 + a2 * (y - 1) * (y - 1) - a2 * b2;
        while (y >= 0) {
            plot4(res, x, y);
            if (d2 > 0) { y--; dy -= 2 * a2; d2 += a2 - dy; }
            else { y--; x++; dx += 2 * b2; dy -= 2 * a2; d2 += dx - dy + a2; }
        }
        return res;
    }

    private void plot4(List<Point> res, long x, long y) {
        res.add(new Point((int) (getCx() + x), (int) (getCy() + y)));
        res.add(new Point((int) (getCx() - x), (int) (getCy() + y)));
        res.add(new Point((int) (getCx() + x), (int) (getCy() - y)));
        res.add(new Point((int) (getCx() - x), (int) (getCy() - y)));
    }

    @Override
    public double distanceTo(int px, int py) {
        double nx = (px - getCx()) / (double) getSize(), ny = (py - getCy()) / (double) b();
        return Math.abs(Math.hypot(nx, ny) - 1) * getSize() * ratio;
    }

    @Override public boolean handleKey(char key) {
        if (key == 'a') { ratio = Math.min(1.5, ratio + 0.05); return true; }
        if (key == 'd') { ratio = Math.max(0.1, ratio - 0.05); return true; }
        return false;
    }

    @Override public String extraHelp() { return "A/D — сплюснутость"; }
}
