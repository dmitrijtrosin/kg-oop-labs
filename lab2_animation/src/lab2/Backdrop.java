package lab2;

import java.awt.*;

/** Небо — фон сцены с градиентом. */
public class Backdrop implements Drawable {
    private final int w, h;
    public Backdrop(int w, int h) { this.w = w; this.h = h; }
    @Override public void draw(Graphics2D g) {
        g.setPaint(Brushes.gradient(0, 0, new Color(110, 180, 255), 0, 380, new Color(210, 235, 255)));
        g.fillRect(0, 0, w, h);
    }
}
