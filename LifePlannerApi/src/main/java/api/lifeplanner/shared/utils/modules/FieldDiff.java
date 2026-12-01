package api.lifeplanner.shared.utils.modules;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Description: Builds a list of {@link FieldChange} entries, skipping no-op (equal) values.
 */

public final class FieldDiff {

    private static final int MAX_VALUE_LENGTH = 2000;

    private final List<FieldChange> changes = new ArrayList<>();

    private FieldDiff() { }

    public static FieldDiff empty() {
        return new FieldDiff();
    }

    public static FieldDiff of(String field, Object oldValue, Object newValue) {
        return new FieldDiff().and(field, oldValue, newValue);
    }

    public FieldDiff and(String field, Object oldValue, Object newValue) {
        String oldNormalized = normalize(oldValue);
        String newNormalized = normalize(newValue);
        if (Objects.equals(oldNormalized, newNormalized)) {
            return this;
        }
        changes.add(new FieldChange(field, oldNormalized, newNormalized));
        return this;
    }

    public boolean isEmpty() {
        return changes.isEmpty();
    }

    public List<FieldChange> build() {
        return List.copyOf(changes);
    }

    private static String normalize(Object value) {
        if (value == null) {
            return null;
        }
        String text;
        if (value instanceof Enum<?> enumValue) {
            text = enumValue.name();
        } else if (value instanceof LocalDateTime dateTime) {
            text = dateTime.toString();
        } else {
            text = String.valueOf(value);
        }
        if (text.length() > MAX_VALUE_LENGTH) {
            return text.substring(0, MAX_VALUE_LENGTH);
        }
        return text;
    }
}
