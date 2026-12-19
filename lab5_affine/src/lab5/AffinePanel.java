package lab5;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.util.List;

/** Панель с графиками: исходная парабола (серая) и преобразованная (красная). */
public class AffinePanel extends PlotPanel {
    private Parabola parabola = new Parabola(0.5, 0, -2);
    private final TransformPipeline pipeline;
    private final Reflection reflection;

    public AffinePanel(TransformPipeline pipeline, Reflection reflection) {
        this.pipeline = pipeline;
        this.reflection = reflection;
    }

    public void setParabola(Parabola p) { parabola = p; repaint(); }
    public Parabola getParabola() { return parabola; }

    private Path2D.Double path(Matrix3 m, double range) {
        Path2D.Double path = new Path2D.Double();
        List<Point2D.Double> pts = parabola.sample(-range, range, 4000);
        boolean first = true;
        for (Point2D.Double p : pts) {
            Point2D.Double s = cs.toScreen(m.apply(p));
            double sx = clamp(s.x), sy = clamp(s.y);
            if (first) { path.moveTo(sx, sy); first = false; } else path.lineTo(sx, sy);
        }
        return path;
    }

    private static double clamp(double v) { return Math.max(-1e5, Math.min(1e5, v)); }

    @Override
    protected void drawContent(Graphics2D g) {
        Matrix3 m = pipeline.combined();

        // линия отражения (если включено)
        if (reflection.isEnabled()) {
            double ang = Math.toRadians(reflection.getLineAngleDeg());
            double len = 1000;
            Point2D.Double a = cs.toScreen(new Point2D.Double(reflection.getPx() - len * Math.cos(ang), reflection.getPy() - len * Math.sin(ang)));
            Point2D.Double b = cs.toScreen(new Point2D.Double(reflection.getPx() + len * Math.cos(ang), reflection.getPy() + len * Math.sin(ang)));
            g.setColor(new Color(0, 150, 0));
            g.setStroke(new BasicStroke(1.2f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[]{8f, 5f}, 0f));
            g.draw(new Line2D.Double(a, b));
        }

        double range = 60;
        g.setStroke(new BasicStroke(2f));
        g.setColor(new Color(150, 150, 150));
        g.draw(path(Matrix3.identity(), range));            // исходная
        g.setColor(new Color(200, 30, 30));
        g.setStroke(new BasicStroke(3f));
        g.draw(path(m, range));                              // преобразованная

        if (!parabola.isDegenerate()) {                      // вершины
            Point2D.Double v0 = cs.toScreen(parabola.vertex());
            Point2D.Double v1 = cs.toScreen(m.apply(parabola.vertex()));
            g.setColor(Color.GRAY);
            g.fillOval((int) v0.x - 4, (int) v0.y - 4, 8, 8);
            g.setColor(new Color(30, 90, 200));
            g.fillOval((int) v1.x - 5, (int) v1.y - 5, 10, 10);
        }

        g.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g.setColor(Color.GRAY);
        g.drawString("серая — исходная парабола", 10, 18);
        g.setColor(new Color(200, 30, 30));
        g.drawString("красная — после преобразований", 10, 34);
    }
}
