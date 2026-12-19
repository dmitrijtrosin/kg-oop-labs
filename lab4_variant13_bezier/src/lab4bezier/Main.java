package lab4bezier;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Лабораторная работа 4 (вариант 13) — кривая Безье (ООП)");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            BezierPanel panel = new BezierPanel();

            JCheckBox poly = new JCheckBox("Опорный многоугольник", true);
            JCheckBox pts = new JCheckBox("Опорные точки", true);
            JButton reset = new JButton("Сбросить");
            poly.addActionListener(e -> panel.setShowPolygon(poly.isSelected()));
            pts.addActionListener(e -> panel.setShowPoints(pts.isSelected()));
            reset.addActionListener(e -> panel.resetPoints());

            JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER));
            bar.add(poly); bar.add(pts); bar.add(reset);

            f.add(panel, BorderLayout.CENTER);
            f.add(bar, BorderLayout.SOUTH);
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
