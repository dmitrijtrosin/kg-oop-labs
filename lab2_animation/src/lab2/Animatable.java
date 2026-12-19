package lab2;

/** Всё, что меняется со временем. Таймер вызывает update() у каждого такого объекта. */
public interface Animatable {
    /** @param dt прошедшее время в секундах */
    void update(double dt);
}
