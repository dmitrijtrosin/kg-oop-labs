package lab2;

import javax.swing.*;
import java.awt.*;

/** Панель с рисунком + управление таймером (кнопки «Старт» / «Стоп»). */
public class ScenePanel extends JPanel {
    private static final int DELAY_MS = 30;
    private final Scene scene;
    private final Timer timer;

    public ScenePanel(Scene scene) {
        this.scene = scene;
        setPreferredSize(new Dimension(820, 520));
        timer = new Timer(DELAY_MS, e -> {
            scene.update(DELAY_MS / 1000.0);
            repaint();
        });
    }

    public void start() { timer.start(); }
    public void stop() { timer.stop(); }
    public boolean isRunning() { return timer.isRunning(); }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        scene.draw(g);
        g.dispose();
    }
}
