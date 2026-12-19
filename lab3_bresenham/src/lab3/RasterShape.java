package lab3;

import java.awt.Color;
import java.awt.Point;
import java.util.List;

/**
 * Абстрактная растровая фигура. Хранит центр, размер и цвет (инкапсуляция),
 * а способ растеризации алгоритмом Брезенхейма определяют наследники (полиморфизм).
 */
public abstract class RasterShape {
    private int cx, cy;          // центр в «виртуальных» пикселях
    private int size;            // базовый размер (длина/радиус/полуось)
    private final Color color;
    private final String name;

    protected RasterShape(String name, int cx, int cy, int size, Color color) {
        this.name = name;
        this.cx = cx;
        this.cy = cy;
        this.size = size;
        this.color = color;
    }

    /** Возвращает список пикселей фигуры, посчитанных целочисленным алгоритмом Брезенхейма. */
    public abstract List<Point> rasterize();

    /** Расстояние от точки до фигуры (для выбора мышью). */
    public abstract double distanceTo(int px, int py);

    /** Подсказка по клавишам, специфичным для фигуры. */
    public abstract String extraHelp();

    /** Реакция на специфичные клавиши (поворот, углы дуги и т.д.). Возвращает true, если обработано. */
    public boolean handleKey(char key) { return false; }

    public void moveBy(int dx, int dy) { cx += dx; cy += dy; }
    public void setCenter(int x, int y) { cx = x; cy = y; }
    public void resizeBy(int delta) { size = Math.max(2, size + delta); }

    public int getCx() { return cx; }
    public int getCy() { return cy; }
    public int getSize() { return size; }
    public Color getColor() { return color; }
    public String getName() { return name; }
}
