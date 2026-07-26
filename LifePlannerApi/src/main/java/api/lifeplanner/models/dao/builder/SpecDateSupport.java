package api.lifeplanner.models.dao.builder;

import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Description: Shared JPA {@link Specification} helpers for ISO-8601 timestamps and “last N calendar days from start of today” filters on any persistent attribute name; used by {@link SpecDateAxis}.
 */

public final class SpecDateSupport {

    private SpecDateSupport() { }

    /**
     * WHERE {@code attribute} &gt;= parsed ISO_LOCAL_DATE_TIME
     */
    public static <T> Specification<T> greaterOrEqualIso(String attribute, String isoDateTime) {
        LocalDateTime dateTime = LocalDateTime.parse(isoDateTime, DateTimeFormatter.ISO_DATE_TIME);
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get(attribute), dateTime);
    }

    /**
     * WHERE {@code attribute} &lt;= parsed ISO_LOCAL_DATE_TIME
     */
    public static <T> Specification<T> lessOrEqualIso(String attribute, String isoDateTime) {
        LocalDateTime dateTime = LocalDateTime.parse(isoDateTime, DateTimeFormatter.ISO_DATE_TIME);
        return (root, query, cb) -> cb.lessThanOrEqualTo(root.get(attribute), dateTime);
    }

    /**
     * WHERE {@code attribute} &gt;= start_of_day(today - {@code days}) in the JVM default timezone
     */
    public static <T> Specification<T> greaterOrEqualLastDaysStartOfDay(String attribute, Integer days) {
        ZoneId zone = ZoneId.systemDefault();
        LocalDateTime start = LocalDate.now(zone).minusDays(days.longValue()).atStartOfDay();
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get(attribute), start);
    }
}
