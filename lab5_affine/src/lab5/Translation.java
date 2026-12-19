package lab5;

public class Translation extends Transformation {
    private double dx, dy;

    public Translation() { super("Перенос"); }

    public void set(double dx, double dy) { this.dx = dx; this.dy = dy; }

    @Override public Matrix3 matrix() { return Matrix3.translation(dx, dy); }
}
