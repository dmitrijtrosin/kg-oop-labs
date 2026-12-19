package lab5;

import javax.swing.*;
import java.awt.*;

public class Main {
    private static JSpinner spinner(double v, double min, double max, double step) {
        JSpinner s = new JSpinner(new SpinnerNumberModel(v, min, max, step));
        ((JSpinner.NumberEditor) s.getEditor()).getTextField().setColumns(5);
        return s;
    }

    private static double val(JSpinner s) { return ((Number) s.getValue()).doubleValue(); }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Лабораторная работа 5 — аффинные преобразования параболы (ООП)");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            Reflection refl = new Reflection();
            Rotation rot = new Rotation();
            Translation tr = new Translation();
            refl.setEnabled(false); rot.setEnabled(false); tr.setEnabled(false);
            TransformPipeline pipe = new TransformPipeline();
            pipe.add(refl);   // порядок: отражение → поворот → перенос
            pipe.add(rot);
            pipe.add(tr);
            AffinePanel plot = new AffinePanel(pipe, refl);

            // --- парабола ---
            JSpinner pa = spinner(0.5, -20, 20, 0.1), pb = spinner(0, -50, 50, 0.1), pc = spinner(-2, -50, 50, 0.1);
            // --- отражение ---
            JCheckBox cr = new JCheckBox("Отражение");
            JSpinner rAng = spinner(0, -180, 180, 5), rx = spinner(0, -50, 50, 0.5), ry = spinner(0, -50, 50, 0.5);
            JButton ox = new JButton("Ось X"), oy = new JButton("Ось Y"), diag = new JButton("y = x");
            // --- поворот ---
            JCheckBox cro = new JCheckBox("Поворот");
            JSpinner oAng = spinner(30, -360, 360, 5), ox0 = spinner(0, -50, 50, 0.5), oy0 = spinner(0, -50, 50, 0.5);
            // --- перенос ---
            JCheckBox ctr = new JCheckBox("Перенос");
            JSpinner dx = spinner(2, -50, 50, 0.5), dy = spinner(1, -50, 50, 0.5);

            Runnable update = () -> {
                plot.setParabola(new Parabola(val(pa), val(pb), val(pc)));
                refl.set(val(rAng), val(rx), val(ry)); refl.setEnabled(cr.isSelected());
                rot.set(val(oAng), val(ox0), val(oy0)); rot.setEnabled(cro.isSelected());
                tr.set(val(dx), val(dy)); tr.setEnabled(ctr.isSelected());
                plot.repaint();
            };
            for (JSpinner s : new JSpinner[]{pa, pb, pc, rAng, rx, ry, oAng, ox0, oy0, dx, dy}) s.addChangeListener(e -> update.run());
            for (JCheckBox c : new JCheckBox[]{cr, cro, ctr}) c.addActionListener(e -> update.run());
            ox.addActionListener(e -> { rAng.setValue(0.0); rx.setValue(0.0); ry.setValue(0.0); cr.setSelected(true); update.run(); });
            oy.addActionListener(e -> { rAng.setValue(90.0); rx.setValue(0.0); ry.setValue(0.0); cr.setSelected(true); update.run(); });
            diag.addActionListener(e -> { rAng.setValue(45.0); rx.setValue(0.0); ry.setValue(0.0); cr.setSelected(true); update.run(); });

            JPanel side = new JPanel();
            side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
            side.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
            side.add(group("Парабола y = a·x² + b·x + c", null, row("a", pa), row("b", pb), row("c", pc)));
            side.add(group(null, cr, row("угол прямой, °", rAng), row("точка прямой x", rx), row("точка прямой y", ry), row(ox, oy, diag)));
            side.add(group(null, cro, row("угол, °", oAng), row("центр x", ox0), row("центр y", oy0)));
            side.add(group(null, ctr, row("Δx", dx), row("Δy", dy)));
            JLabel note = new JLabel("<html>Порядок: отражение → поворот → перенос.<br>ПКМ — сдвиг, колесо — масштаб.</html>");
            note.setAlignmentX(Component.LEFT_ALIGNMENT);
            side.add(note);
            JButton reset = new JButton("Сброс вида");
            reset.addActionListener(e -> plot.resetView());
            side.add(Box.createVerticalStrut(6));
            side.add(reset);

            f.add(plot, BorderLayout.CENTER);
            f.add(side, BorderLayout.EAST);
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
            update.run();
        });
    }

    private static JPanel row(String label, JSpinner s) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 1));
        p.add(new JLabel(label)); p.add(s);
        return p;
    }

    private static JPanel row(JComponent... cs) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 1));
        for (JComponent c : cs) p.add(c);
        return p;
    }

    private static JPanel group(String title, JCheckBox check, JPanel... rows) {
        JPanel g = new JPanel();
        g.setLayout(new BoxLayout(g, BoxLayout.Y_AXIS));
        g.setBorder(title != null ? BorderFactory.createTitledBorder(title)
                                  : BorderFactory.createEtchedBorder());
        if (check != null) { check.setAlignmentX(Component.LEFT_ALIGNMENT); g.add(check); }
        for (JPanel r : rows) { r.setAlignmentX(Component.LEFT_ALIGNMENT); g.add(r); }
        return g;
    }
}
