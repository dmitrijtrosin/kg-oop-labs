package lab3;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Лабораторная работа 3 — алгоритм Брезенхейма (ООП)");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.add(new CanvasPanel());
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
