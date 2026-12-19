package lab1;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/** Сцена — коллекция Drawable. Рисует всё полиморфно, не зная конкретных типов. */
public class Scene implements Drawable {
    private final List<Drawable> items = new ArrayList<>();

    public void add(Drawable d) { items.add(d); }
    public List<Drawable> getItems() { return items; }

    @Override
    public void draw(Graphics2D g) {
        for (Drawable d : items) d.draw(g);
    }

    /** Строит сцену «Домик». */
    public static Scene createHouseScene(int w, int h) {
        Scene s = new Scene();
        s.add(new Backdrop(w, h));
        s.add(new Sun(700, 90, 40));
        s.add(new Cloud(120, 70));
        s.add(new Cloud(400, 110));
        s.add(new Ground(0, 380, w, h - 380));
        s.add(new Tree(110, 340));
        s.add(new Wall(280, 230, 280, 190, Brushes.hatch(Brushes.Pattern.BRICKS, new Color(130, 40, 20), new Color(205, 105, 70))));
        s.add(new Roof(280, 230, 280, 110, new Color(110, 30, 30)));
        s.add(new Window(310, 270, 70));
        s.add(new Window(460, 270, 70));
        s.add(new Door(395, 330, 50, 90));
        s.add(new Fence(580, 380, 8));
        s.add(new Label("Мой уютный домик", 270, 40, new Font("Serif", Font.BOLD | Font.ITALIC, 30), new Color(30, 30, 100)));
        s.add(new Label("Лабораторная работа №1 — Graphics (ООП)", 20, h - 20, new Font("SansSerif", Font.PLAIN, 16), Color.WHITE));
        return s;
    }
}
