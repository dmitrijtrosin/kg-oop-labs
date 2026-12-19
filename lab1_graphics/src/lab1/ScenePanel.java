package lab1;

import javax.swing.*;
import java.awt.*;

public class ScenePanel extends JPanel {
    private final Scene scene;

    public ScenePanel(Scene scene) {
        this.scene = scene;
        setPreferredSize(new Dimension(820, 520));
    }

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
