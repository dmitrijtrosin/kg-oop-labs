package lab2;

import java.awt.*;
import java.awt.geom.AffineTransform;

/** Объект, форма которого описывается java.awt.Shape, расположенной в локальных координатах. */
public abstract class ShapeObject extends SceneObject {
    protected ShapeObject(double x, double y, Paint fill, Color outline, float lw) {
        super(x, y, fill, outline, lw);
    }

    /** Форма в локальных координатах (начало — в точке (x, y) объекта). */
    protected abstract Shape localShape();

    private Shape worldShape() {
        return AffineTransform.getTranslateInstance(getX(), getY()).createTransformedShape(localShape());
    }

    @Override protected void fillShape(Graphics2D g) { g.fill(worldShape()); }
    @Override protected void strokeShape(Graphics2D g) { g.draw(worldShape()); }
}
