package lab5;

import java.awt.geom.Point2D;

/** Матрица 3×3 однородных координат (неизменяемая). Точка — вектор-столбец (x, y, 1): p' = M · p. */
public final class Matrix3 {
    private final double[][] m;

    private Matrix3(double[][] m) { this.m = m; }

    public static Matrix3 identity() {
        return new Matrix3(new double[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}});
    }

    public static Matrix3 translation(double dx, double dy) {
        return new Matrix3(new double[][]{{1, 0, dx}, {0, 1, dy}, {0, 0, 1}});
    }

    public static Matrix3 rotation(double rad) {
        double c = Math.cos(rad), s = Math.sin(rad);
        return new Matrix3(new double[][]{{c, -s, 0}, {s, c, 0}, {0, 0, 1}});
    }

    /** Отражение относительно прямой, проходящей через начало координат под углом rad к оси X. */
    public static Matrix3 reflectionAcrossLine(double rad) {
        double c = Math.cos(2 * rad), s = Math.sin(2 * rad);
        return new Matrix3(new double[][]{{c, s, 0}, {s, -c, 0}, {0, 0, 1}});
    }

    /** this · other — сначала применяется other, затем this. */
    public Matrix3 times(Matrix3 o) {
        double[][] r = new double[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                for (int k = 0; k < 3; k++) r[i][j] += m[i][k] * o.m[k][j];
        return new Matrix3(r);
    }

    public Point2D.Double apply(Point2D p) {
        return new Point2D.Double(m[0][0] * p.getX() + m[0][1] * p.getY() + m[0][2],
                                  m[1][0] * p.getX() + m[1][1] * p.getY() + m[1][2]);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (double[] row : m) sb.append(String.format("[% .3f % .3f % .3f]%n", row[0], row[1], row[2]));
        return sb.toString();
    }
}
