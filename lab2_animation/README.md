# Лабораторная работа 2 — анимация (Timer)

**Задание.** Анимация рисунка из ЛР1 с помощью `javax.swing.Timer`; запуск и остановка кнопками на форме.

## Запуск

Нужен JDK 17+ (проверено на 21).

```bash
# Linux / macOS
./run.sh
# Windows
run.bat
```

Или вручную: `javac -encoding UTF-8 -d out src/lab2/*.java && java -cp out lab2.Main`

Проект также можно открыть в IntelliJ IDEA / Eclipse / VS Code (папка `src` — корень исходников).

## Управление

Кнопки «Старт» / «Стоп». Движутся солнце (с вращением лучей), облака и машина (с вращающимися колёсами).

## Применение ООП

| Принцип | Где |
|---|---|
| Абстракция | интерфейс `Animatable` (`update(dt)`) рядом с `Drawable` |
| Наследование | `AnimatedSun extends Sun`, `AnimatedCloud extends Cloud`, `Car extends ShapeObject` |
| Множественная реализация интерфейсов | `AnimatedSun`, `Car` — одновременно `Drawable` и `Animatable` |
| Полиморфизм | `Scene.update(dt)` обновляет все `Animatable`, `Scene.draw()` — все `Drawable` |
| Инкапсуляция | скорость, фаза, угол колёс скрыты внутри классов; `rayPhase` — `protected` для наследников |
