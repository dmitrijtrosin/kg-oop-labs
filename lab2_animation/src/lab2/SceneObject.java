package lab2;

import java.awt.*;

/**
 * Базовый класс объектов сцены (наследование + инкапсуляция).
 * Хранит положение и стиль, а конкретную геометрию рисуют наследники.
 */
public abstract class SceneObject implements Drawable {
    private double x;
    private double y;
    private Paint fill;
    private Color outline;
    private float lineWidth;

    protected SceneObject(double x, double y, Paint fill, Color outline, float lineWidth) {
        this.x = x;
        this.y = y;
        this.fill = fill;
        this.outline = outline;
        this.lineWidth = lineWidth;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public void setPosition(double x, double y) { this.x = x; this.y = y; }
    public Paint getFill() { return fill; }
    public void setFill(Paint fill) { this.fill = fill; }
    public Color getOutline() { return outline; }
    public float getLineWidth() { return lineWidth; }

    /** Шаблонный метод: общая схема отрисовки, а форму задаёт наследник. */
    @Override
    public final void draw(Graphics2D g) {
        Paint oldPaint = g.getPaint();
        Stroke oldStroke = g.getStroke();
        if (fill != null) {
            g.setPaint(fill);
            fillShape(g);
        }
        if (outline != null) {
            g.setColor(outline);
            g.setStroke(new BasicStroke(lineWidth));
            strokeShape(g);
        }
        g.setPaint(oldPaint);
        g.setStroke(oldStroke);
    }

    protected abstract void fillShape(Graphics2D g);
    protected abstract void strokeShape(Graphics2D g);
}
