package lab1;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Лабораторная работа 1 — рисунок (ООП)");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.add(new ScenePanel(Scene.createHouseScene(820, 520)));
            f.pack();
            f.setLocationRelativeTo(null);
            f.setResizable(false);
            f.setVisible(true);
        });
    }
}
