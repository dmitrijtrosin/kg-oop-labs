package lab2;

import java.awt.*;

/** Текстовая надпись. */
public class Label implements Drawable {
    private final String text;
    private final int x, y;
    private final Font font;
    private final Color color;

    public Label(String text, int x, int y, Font font, Color color) {
        this.text = text; this.x = x; this.y = y; this.font = font; this.color = color;
    }

    @Override
    public void draw(Graphics2D g) {
        g.setFont(font);
        g.setColor(color);
        g.drawString(text, x, y);
    }
}
