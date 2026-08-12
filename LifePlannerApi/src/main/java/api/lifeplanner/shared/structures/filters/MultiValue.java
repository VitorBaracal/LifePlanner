package api.lifeplanner.shared.structures.filters;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/**
 * Created at: 03/08/2026
 * Author: Vitor Guimarães TI
 * Description: Holds one or more typed filter values for GET multi-value (OR) filters. JSON may send a scalar or an array.
 */

public final class MultiValue<T> implements Iterable<T> {

    private final List<T> values;

    private MultiValue(List<T> values) {
        this.values = List.copyOf(values);
    }

    public static <T> MultiValue<T> of(T value) {
        Objects.requireNonNull(value, "value");
        return new MultiValue<>(List.of(value));
    }

    public static <T> MultiValue<T> of(Collection<? extends T> values) {
        Objects.requireNonNull(values, "values");
        if (values.isEmpty()) {
            throw new IllegalArgumentException("values must not be empty");
        }
        return new MultiValue<>(List.copyOf(values));
    }

    public List<T> values() {
        return values;
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    public int size() {
        return values.size();
    }

    @Override
    public Iterator<T> iterator() {
        return values.iterator();
    }
}
