package lab3;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

/** Дуга окружности: алгоритм средней точки (вариант Брезенхейма) в 8 октантах + фильтр по углу. */
public class BresenhamArc extends RasterShape {
    private int startDeg = 20;
    private int sweepDeg = 250;

    public BresenhamArc(int cx, int cy, int r, Color color) {
        super("Дуга окружности", cx, cy, r, color);
    }

    @Override
    public List<Point> rasterize() {
        List<Point> res = new ArrayList<>();
        int x = 0, y = getSize();
        int d = 3 - 2 * getSize();
        while (y >= x) {
            addOctants(res, x, y);
            if (d < 0) d += 4 * x + 6;
            else { d += 4 * (x - y) + 10; y--; }
            x++;
        }
        return res;
    }

    private void addOctants(List<Point> res, int x, int y) {
        int[][] q = {{x, y}, {y, x}, {-x, y}, {-y, x}, {x, -y}, {y, -x}, {-x, -y}, {-y, -x}};
        for (int[] p : q) {
            if (inSector(p[0], p[1])) res.add(new Point(getCx() + p[0], getCy() - p[1]));
        }
    }

    private boolean inSector(int dx, int dy) {
        double a = Math.toDegrees(Math.atan2(dy, dx));
        if (a < 0) a += 360;
        double rel = (a - startDeg + 720) % 360;
        return rel <= sweepDeg;
    }

    @Override
    public double distanceTo(int px, int py) {
        return Math.abs(Math.hypot(px - getCx(), py - getCy()) - getSize());
    }

    @Override public boolean handleKey(char key) {
        switch (key) {
            case 'q' -> startDeg = (startDeg + 10) % 360;
            case 'e' -> startDeg = (startDeg - 10 + 360) % 360;
            case 'a' -> sweepDeg = Math.min(360, sweepDeg + 10);
            case 'd' -> sweepDeg = Math.max(10, sweepDeg - 10);
            default -> { return false; }
        }
        return true;
    }

    @Override public String extraHelp() { return "Q/E — начало дуги, A/D — угол раствора"; }
}
