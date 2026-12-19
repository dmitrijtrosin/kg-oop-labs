package lab2;

import java.awt.Graphics2D;

/** Абстракция: любой объект, который умеет нарисовать себя на сцене. */
public interface Drawable {
    void draw(Graphics2D g);
}
