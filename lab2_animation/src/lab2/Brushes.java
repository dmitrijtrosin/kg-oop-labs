package lab2;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

/** Фабрика кистей: сплошная, градиентная и несколько штриховых шаблонов (TexturePaint). */
public final class Brushes {
    public enum Pattern { BRICKS, HORIZONTAL, DIAGONAL, CROSS, DOTS }

    private Brushes() { }

    public static Paint solid(Color c) {
        return c;
    }

    public static Paint gradient(int x1, int y1, Color c1, int x2, int y2, Color c2) {
        return new GradientPaint(x1, y1, c1, x2, y2, c2);
    }

    /** Кисть-шаблон: рисует маленькую плитку (tile) и повторяет её. */
    public static Paint hatch(Pattern p, Color fg, Color bg) {
        int s = 12;
        BufferedImage img = new BufferedImage(s, s, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setColor(bg);
        g.fillRect(0, 0, s, s);
        g.setColor(fg);
        switch (p) {
            case BRICKS -> {
                g.drawLine(0, 0, s, 0);
                g.drawLine(0, s / 2, s, s / 2);
                g.drawLine(0, 0, 0, s / 2);
                g.drawLine(s / 2, s / 2, s / 2, s);
            }
            case HORIZONTAL -> {
                g.drawLine(0, 2, s, 2);
                g.drawLine(0, 8, s, 8);
            }
            case DIAGONAL -> {
                g.drawLine(0, s, s, 0);
                g.drawLine(-s / 2, s / 2, s / 2, -s / 2);
                g.drawLine(s / 2, s + s / 2, s + s / 2, s / 2);
            }
            case CROSS -> {
                g.drawLine(s / 2, 0, s / 2, s);
                g.drawLine(0, s / 2, s, s / 2);
            }
            case DOTS -> {
                g.fillOval(2, 2, 3, 3);
                g.fillOval(8, 8, 3, 3);
            }
        }
        g.dispose();
        return new TexturePaint(img, new Rectangle2D.Double(0, 0, s, s));
    }
}
