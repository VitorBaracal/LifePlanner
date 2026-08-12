package api.lifeplanner.models.dao.builder;

import api.lifeplanner.shared.structures.filters.BaseFilters;
import api.lifeplanner.shared.structures.filters.MultiValue;
import api.lifeplanner.shared.structures.pagination.PaginationRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Collection;
import java.util.function.Function;

/**
 * Created at: 19/04/2026
 * Author: Vitor Guimarães TI
 * Description: Utility for composing JPA {@link Specification} chains conditionally and for paginated {@code findAll} with a safe last-page fallback, shared by GET service events.
 */

public final class SpecBuilder {

    private SpecBuilder() { }

    /**
     * Applies a Specification to the current spec chain only if the value is non-null.
     */
    public static <T, V> Specification<T> applyIf(Specification<T> spec, V specField, Function<V, Specification<T>> specDao) {
        if (specField == null) {
            return spec;
        }
        return spec.and(specDao.apply(specField));
    }

    /**
     * Applies OR of per-value Specifications when the collection is non-null and non-empty (multi-value filters).
     */
    public static <T, V> Specification<T> applyAny(
        Specification<T> spec,
        Collection<V> values,
        Function<V, Specification<T>> specDao
    ) {
        if (values == null || values.isEmpty()) {
            return spec;
        }

        Specification<T> combined = null;
        for (V value : values) {
            if (value == null) {
                continue;
            }
            Specification<T> next = specDao.apply(value);
            combined = combined == null ? next : combined.or(next);
        }

        if (combined == null) {
            return spec;
        }
        return spec.and(combined);
    }

    /**
     * Applies OR filters from a {@link MultiValue} wrapper (null / empty = no-op).
     */
    public static <T, V> Specification<T> applyAny(
        Specification<T> spec,
        MultiValue<V> multiValue,
        Function<V, Specification<T>> specDao
    ) {
        return applyAny(spec, multiValue == null ? null : multiValue.values(), specDao);
    }

    /**
     * Applies {@code created_*} filters from {@link BaseFilters}: {@code createdFrom}/{@code createdTo} range takes precedence,
     * then {@code createdLastDays}, else legacy {@code createdAt}.
     */
    public static <T> Specification<T> applyCreatedDateFilters(
        Specification<T> spec,
        BaseFilters filters,
        SpecDateAxis<T> axis
    ) {
        boolean range = filters.getCreatedFrom() != null || filters.getCreatedTo() != null;
        if (range) {
            spec = applyIf(spec, filters.getCreatedFrom(), axis.from());
            spec = applyIf(spec, filters.getCreatedTo(), axis.to());
        } else if (filters.getCreatedLastDays() != null) {
            spec = applyIf(spec, filters.getCreatedLastDays(), axis.lastDays());
        } else {
            spec = applyIf(spec, filters.getCreatedAt(), axis.at());
        }
        return spec;
    }

    /**
     * Applies {@code updated_*} filters from {@link BaseFilters}: {@code updatedFrom}/{@code updatedTo} range takes precedence,
     * then {@code updatedLastDays}, else legacy {@code updatedAt}.
     */
    public static <T> Specification<T> applyUpdatedDateFilters(
        Specification<T> spec,
        BaseFilters filters,
        SpecDateAxis<T> axis
    ) {
        boolean range = filters.getUpdatedFrom() != null || filters.getUpdatedTo() != null;
        if (range) {
            spec = applyIf(spec, filters.getUpdatedFrom(), axis.from());
            spec = applyIf(spec, filters.getUpdatedTo(), axis.to());
        } else if (filters.getUpdatedLastDays() != null) {
            spec = applyIf(spec, filters.getUpdatedLastDays(), axis.lastDays());
        } else {
            spec = applyIf(spec, filters.getUpdatedAt(), axis.at());
        }
        return spec;
    }

    /**
     * Executes a paginated query and falls back to the last available page if the requested page exceeds totalPages.
     */
    public static <T> Page<T> findAll(JpaSpecificationExecutor<T> dao, Specification<T> spec, PaginationRequest pagination, Sort sort) {
        Page<T> page = dao.findAll(spec, pagination.toPageable(sort));
        if (page.isEmpty() && page.getTotalPages() > 0) {
            return dao.findAll(spec, PageRequest.of(page.getTotalPages() - 1, pagination.getRecordsPerPage(), sort));
        }
        return page;
    }
}
