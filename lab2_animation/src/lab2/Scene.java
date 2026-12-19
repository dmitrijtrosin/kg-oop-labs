package lab2;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/** Сцена: хранит и рисуемые, и анимируемые объекты. */
public class Scene implements Drawable, Animatable {
    private final List<Drawable> items = new ArrayList<>();
    private final List<Animatable> animated = new ArrayList<>();

    /** Добавляет объект; если он Animatable — регистрирует и для анимации. */
    public void add(Drawable d) {
        items.add(d);
        if (d instanceof Animatable a) animated.add(a);
    }

    @Override public void draw(Graphics2D g) { for (Drawable d : items) d.draw(g); }
    @Override public void update(double dt) { for (Animatable a : animated) a.update(dt); }

    public static Scene createHouseScene(int w, int h) {
        Scene s = new Scene();
        s.add(new Backdrop(w, h));
        s.add(new AnimatedSun(w / 2.0, 400, 380, 340, 40, 14));
        s.add(new AnimatedCloud(120, 70, 18, w));
        s.add(new AnimatedCloud(420, 110, 11, w));
        s.add(new Ground(0, 380, w, h - 380));
        s.add(new Road(0, 450, w, 60));
        s.add(new Tree(110, 340));
        s.add(new Wall(280, 230, 280, 190, Brushes.hatch(Brushes.Pattern.BRICKS, new Color(130, 40, 20), new Color(205, 105, 70))));
        s.add(new Roof(280, 230, 280, 110, new Color(110, 30, 30)));
        s.add(new Window(310, 270, 70));
        s.add(new Window(460, 270, 70));
        s.add(new Door(395, 330, 50, 90));
        s.add(new Fence(580, 380, 8));
        s.add(new Car(-140, 497, 110, w));
        s.add(new Label("Мой уютный домик", 270, 40, new Font("Serif", Font.BOLD | Font.ITALIC, 30), new Color(30, 30, 100)));
        s.add(new Label("Лаб. работа №2 — Timer", 20, 25, new Font("SansSerif", Font.PLAIN, 13), Color.DARK_GRAY));
        return s;
    }
}
