package lab5;

/** Отражение относительно прямой, проходящей через точку (px, py) под углом lineAngleDeg к оси X. */
public class Reflection extends Transformation {
    private double lineAngleDeg, px, py;

    public Reflection() { super("Отражение"); }

    public void set(double lineAngleDeg, double px, double py) {
        this.lineAngleDeg = lineAngleDeg; this.px = px; this.py = py;
    }

    public double getLineAngleDeg() { return lineAngleDeg; }
    public double getPx() { return px; }
    public double getPy() { return py; }

    @Override
    public Matrix3 matrix() {
        return Matrix3.translation(px, py)
                .times(Matrix3.reflectionAcrossLine(Math.toRadians(lineAngleDeg)))
                .times(Matrix3.translation(-px, -py));
    }
}
