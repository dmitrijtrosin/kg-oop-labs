package lab4parabola;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Лабораторная работа 4 — парабола (ООП)");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JTabbedPane tabs = new JTabbedPane();
            tabs.addTab("1. По уравнению", new EquationPanel());
            tabs.addTab("2. По трём точкам", new ThreePointPanel());
            f.add(tabs);
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
