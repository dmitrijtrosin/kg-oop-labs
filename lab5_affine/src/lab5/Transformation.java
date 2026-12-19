package lab5;

/** Абстрактное аффинное преобразование. Наследники лишь строят свою матрицу. */
public abstract class Transformation {
    private final String name;
    private boolean enabled = true;

    protected Transformation(String name) { this.name = name; }

    public abstract Matrix3 matrix();

    public String getName() { return name; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    /** Матрица с учётом флага «включено». */
    public Matrix3 effectiveMatrix() { return enabled ? matrix() : Matrix3.identity(); }
}
