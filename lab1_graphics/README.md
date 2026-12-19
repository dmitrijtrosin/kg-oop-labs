# Лабораторная работа 1 — рисунок на Graphics

**Задание.** Рисунок из геометрических примитивов и методов `Graphics`: 1–2 надписи, разные цвета линий и кисти, шаблоны кисти (тема — домик).

## Запуск

Нужен JDK 17+ (проверено на 21).

```bash
# Linux / macOS
./run.sh
# Windows
run.bat
```

Или вручную: `javac -encoding UTF-8 -d out src/lab1/*.java && java -cp out lab1.Main`

Проект также можно открыть в IntelliJ IDEA / Eclipse / VS Code (папка `src` — корень исходников).

## Управление

Статичный рисунок, управления нет.

## Применение ООП

| Принцип | Где |
|---|---|
| Абстракция | интерфейс `Drawable`, абстрактные `SceneObject`, `ShapeObject` |
| Инкапсуляция | поля положения/стиля в `SceneObject` приватные, доступ через геттеры/сеттеры |
| Наследование | `Wall`, `Roof`, `Window`, `Door`, `Sun`, `Cloud`, `Ground`, `Fence` ← `ShapeObject` ← `SceneObject` |
| Полиморфизм | `Scene.draw()` вызывает `draw()` у списка `Drawable`, не зная конкретных типов |
| Шаблонный метод | `SceneObject.draw()` (final) → `fillShape()` / `strokeShape()` |
| Композиция | `Tree` = ствол + крона; `Scene` содержит объекты |
| Фабрика | `Brushes` (сплошная, градиент, штриховые `TexturePaint`) |
