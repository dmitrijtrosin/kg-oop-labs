package lab2;

/** Солнце движется по дуге над горизонтом, лучи вращаются. */
public class AnimatedSun extends Sun implements Animatable {
    private final double cx, cy, rx, ry, period;
    private double t = 0.05;

    public AnimatedSun(double cx, double cy, double rx, double ry, double r, double periodSec) {
        super(cx - rx, cy, r);
        this.cx = cx; this.cy = cy; this.rx = rx; this.ry = ry; this.period = periodSec;
    }

    @Override
    public void update(double dt) {
        t += dt / period;
        if (t > 1) t -= 1;
        double a = Math.PI * (1 - t);                 // от левой точки дуги к правой
        setPosition(cx + rx * Math.cos(a), cy - ry * Math.sin(a));
        rayPhase += dt * 0.8;
    }
}
