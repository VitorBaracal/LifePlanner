package api.lifeplanner.models.structures.base;

import api.lifeplanner.models.structures.pagination.PaginationResponse;
import api.lifeplanner.models.structures.error.ErrorResponse;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import org.springframework.data.domain.Page;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Base class for all API response structures. Standardizes response structure used by all API endpoints.
 */

@JsonPropertyOrder({ "errors", "pagination", "data" })
public class BaseResponse<T> {

    /**
     * Error information. Will be null when the operation succeeds.
     */
    private final ErrorResponse errors;

    /**
     * Pagination metadata. Present only when the operation succeeds and the endpoint supports pagination.
     */
    private final PaginationResponse pagination;

    /**
     * Response data. Will be null when the operation fails.
     */
    private final T data;

    /**
     * Constructor available for endpoint-specific response DTOs.
     */
    protected BaseResponse() {
        this(null, null, null);
    }

    private BaseResponse(ErrorResponse errors, PaginationResponse pagination, T data) {
        this.errors = errors;
        this.pagination = pagination;
        this.data = data;
    }

    /**
     * Success response list objects for POST, PUT and DELETE endpoints with fixed pagination
     */
    public static <T> BaseResponse<List<T>> successList(List<T> data) {

        PaginationResponse pagination = new PaginationResponse(
                data.size(),
                data.size(),
                1,
                1
        );
        return new BaseResponse<>(null, pagination, data);
    }

    /**
     * Success response for {@code ?structure=true} on GET list endpoints: {@code data} holds {@code entityFilters} and {@code dateFilters} with synthetic pagination matching total field count.
     */
    public static BaseResponse<Map<String, Object>> successGroupedFilters(
        List<Map<String, Object>> entityFilters,
        List<Map<String, Object>> dateFilters
    ) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("entityFilters", entityFilters);
        data.put("dateFilters", dateFilters);
        int total = entityFilters.size() + dateFilters.size();
        PaginationResponse pagination = new PaginationResponse(total, total, 1, 1);
        return new BaseResponse<>(null, pagination, data);
    }

    /**
     * Success response for {@code ?structure=true} on POST, PUT and DELETE (and GET without {@link api.lifeplanner.models.structures.filters.BaseFilters}): {@code data} holds only {@code entityFilters}.
     */
    public static BaseResponse<Map<String, Object>> successEntityFilters(List<Map<String, Object>> entityFilters) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("entityFilters", entityFilters);
        PaginationResponse pagination = new PaginationResponse(entityFilters.size(), entityFilters.size(), 1, 1);
        return new BaseResponse<>(null, pagination, data);
    }

    /**
     * Success response for GET endpoints with real pagination from Spring Data Page
     */
    public static <T> BaseResponse<List<T>> successPage(Page<T> page) {
        return new BaseResponse<>(null, PaginationResponse.fromPage(page), page.getContent());
    }

    /**
     * Failure response
     */
    public static <T> BaseResponse<T> failure(String code, String message) {
        return new BaseResponse<>(new ErrorResponse(code, message), null, null);
    }

    public ErrorResponse getErrors() {
        return errors;
    }

    public PaginationResponse getPagination() {
        return pagination;
    }

    public T getData() {
        return data;
    }
}
