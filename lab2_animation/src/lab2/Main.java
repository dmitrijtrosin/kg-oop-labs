package lab2;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Лабораторная работа 2 — анимация (ООП)");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ScenePanel panel = new ScenePanel(Scene.createHouseScene(820, 520));

            JButton start = new JButton("Старт");
            JButton stop = new JButton("Стоп");
            stop.setEnabled(false);
            start.addActionListener(e -> { panel.start(); start.setEnabled(false); stop.setEnabled(true); });
            stop.addActionListener(e -> { panel.stop(); start.setEnabled(true); stop.setEnabled(false); });

            JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER));
            controls.add(start);
            controls.add(stop);

            f.add(panel, BorderLayout.CENTER);
            f.add(controls, BorderLayout.SOUTH);
            f.pack();
            f.setLocationRelativeTo(null);
            f.setResizable(false);
            f.setVisible(true);
        });
    }
}
