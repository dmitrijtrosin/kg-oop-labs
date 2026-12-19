package lab5;

import java.util.ArrayList;
import java.util.List;

/** Цепочка преобразований: применяются по порядку списка (первое — первым). */
public class TransformPipeline {
    private final List<Transformation> steps = new ArrayList<>();

    public void add(Transformation t) { steps.add(t); }
    public List<Transformation> getSteps() { return steps; }

    public Matrix3 combined() {
        Matrix3 result = Matrix3.identity();
        for (Transformation t : steps) result = t.effectiveMatrix().times(result);
        return result;
    }
}
