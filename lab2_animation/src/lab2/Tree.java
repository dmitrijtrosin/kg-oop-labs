package lab2;

import java.awt.*;
import java.awt.geom.Ellipse2D;

/** Составной объект: ствол + крона (композиция из других Drawable). */
public class Tree implements Drawable {
    private final Wall trunk;
    private final Crown crown;

    public Tree(double x, double y) {
        trunk = new Wall(x, y, 16, 60, Brushes.hatch(Brushes.Pattern.DIAGONAL, new Color(70, 40, 10), new Color(120, 75, 35)));
        crown = new Crown(x - 32, y - 70);
    }

    @Override
    public void draw(Graphics2D g) {
        trunk.draw(g);
        crown.draw(g);
    }

    private static class Crown extends ShapeObject {
        Crown(double x, double y) {
            super(x, y, Brushes.hatch(Brushes.Pattern.DOTS, new Color(10, 90, 10), new Color(50, 160, 50)),
                  new Color(0, 70, 0), 2f);
        }
        @Override protected Shape localShape() { return new Ellipse2D.Double(0, 0, 80, 90); }
    }
}
