package lab4parabola;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;

/** Задание 1: парабола по явному уравнению y = ax² + bx + c с изменяемыми коэффициентами и масштабом. */
public class EquationPanel extends JPanel {
    private Parabola parabola = new Parabola(1, 0, 0);
    private final JLabel info = new JLabel();
    private final Plot plot = new Plot();

    public EquationPanel() {
        setLayout(new BorderLayout());
        add(plot, BorderLayout.CENTER);

        JSpinner sa = spinner(1), sb = spinner(0), sc = spinner(0);
        Runnable update = () -> {
            parabola = new Parabola(((Number) sa.getValue()).doubleValue(),
                                    ((Number) sb.getValue()).doubleValue(),
                                    ((Number) sc.getValue()).doubleValue());
            refreshInfo();
            plot.repaint();
        };
        sa.addChangeListener(e -> update.run());
        sb.addChangeListener(e -> update.run());
        sc.addChangeListener(e -> update.run());

        JButton zin = new JButton("Масштаб +"), zout = new JButton("Масштаб −"), reset = new JButton("Сброс вида");
        zin.addActionListener(e -> plot.zoomCenter(1.25));
        zout.addActionListener(e -> plot.zoomCenter(0.8));
        reset.addActionListener(e -> plot.resetView());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("a:")); top.add(sa);
        top.add(new JLabel("b:")); top.add(sb);
        top.add(new JLabel("c:")); top.add(sc);
        top.add(zin); top.add(zout); top.add(reset);
        add(top, BorderLayout.NORTH);
        add(info, BorderLayout.SOUTH);
        info.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        refreshInfo();
    }

    private static JSpinner spinner(double v) {
        JSpinner s = new JSpinner(new SpinnerNumberModel(v, -100.0, 100.0, 0.1));
        ((JSpinner.NumberEditor) s.getEditor()).getTextField().setColumns(5);
        return s;
    }

    private void refreshInfo() {
        StringBuilder sb = new StringBuilder("<html>" + parabola);
        if (parabola.isDegenerate()) sb.append(" — a = 0, это прямая");
        else {
            Point2D.Double v = parabola.vertex();
            sb.append(String.format("; вершина (%.3f; %.3f)", v.x, v.y));
        }
        sb.append("<br>ПКМ/СКМ — сдвиг, колесо мыши — масштаб</html>");
        info.setText(sb.toString());
    }

    private class Plot extends PlotPanel {
        @Override protected void drawContent(Graphics2D g) {
            g.setColor(new Color(200, 30, 30));
            g.setStroke(new BasicStroke(2.5f));
            g.draw(parabola.toScreenPath(cs, getWidth()));
            if (!parabola.isDegenerate()) {
                Point2D.Double v = cs.toScreen(parabola.vertex());
                g.setColor(new Color(30, 90, 200));
                g.fillOval((int) v.x - 4, (int) v.y - 4, 8, 8);
            }
        }
    }
}
