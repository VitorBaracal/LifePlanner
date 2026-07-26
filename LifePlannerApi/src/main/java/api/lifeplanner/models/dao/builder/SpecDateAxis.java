package api.lifeplanner.models.dao.builder;

import org.springframework.data.jpa.domain.Specification;

import java.util.function.Function;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Description: Record bundling specification factories for one date axis ({@code created_*} or {@code updated_*}) on an entity: range bounds, last-N-days, or legacy single timestamp; used with {@link SpecBuilder} and {@link api.lifeplanner.models.structures.filters.BaseFilters}.
 */

public record SpecDateAxis<T>(
    Function<String, Specification<T>> from,
    Function<String, Specification<T>> to,
    Function<Integer, Specification<T>> lastDays,
    Function<String, Specification<T>> at
) {

    /**
     * Axis over one persistent timestamp column (e.g. {@code createdAt}, {@code updatedAt}), aligned with {@link api.lifeplanner.models.structures.filters.BaseFilters}.
     */
    public static <T> SpecDateAxis<T> forTimestampAttribute(String attribute) {
        return new SpecDateAxis<>(
            v -> SpecDateSupport.greaterOrEqualIso(attribute, v),
            v -> SpecDateSupport.lessOrEqualIso(attribute, v),
            v -> SpecDateSupport.greaterOrEqualLastDaysStartOfDay(attribute, v),
            v -> SpecDateSupport.greaterOrEqualIso(attribute, v)
        );
    }
}
