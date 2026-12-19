package lab2;

/** Облако плывёт вправо и возвращается слева. */
public class AnimatedCloud extends Cloud implements Animatable {
    private final double speed;
    private final double worldWidth;

    public AnimatedCloud(double x, double y, double speed, double worldWidth) {
        super(x, y);
        this.speed = speed;
        this.worldWidth = worldWidth;
    }

    @Override
    public void update(double dt) {
        double nx = getX() + speed * dt;
        if (nx > worldWidth) nx = -130;
        setPosition(nx, getY());
    }
}
