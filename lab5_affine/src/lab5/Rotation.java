package lab5;

/** Поворот на угол (градусы, против часовой стрелки) вокруг точки (cx, cy). */
public class Rotation extends Transformation {
    private double angleDeg, cx, cy;

    public Rotation() { super("Поворот"); }

    public void set(double angleDeg, double cx, double cy) { this.angleDeg = angleDeg; this.cx = cx; this.cy = cy; }

    @Override
    public Matrix3 matrix() {
        return Matrix3.translation(cx, cy)
                .times(Matrix3.rotation(Math.toRadians(angleDeg)))
                .times(Matrix3.translation(-cx, -cy));
    }
}
