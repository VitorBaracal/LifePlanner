package api.lifeplanner.models.structures.pagination;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

/**
 * Created at: 12/02/2026
 * Author: Vitor Guimarães TI
 * Description: Class representing optional pagination parameters sent by the client. If not provided, default values will be applied.
 */

public class PaginationRequest {

    /**
     * Page number requested by the client. Default value is 1.
     */
    private Integer currentPage = 1;

    /**
     * Number of records per page requested by the client. Default value is 25.
     */
    private Integer recordsPerPage = 25;

    /**
     * Number of the default page can requested by the client.
     */
    public static final int DEFAULT_PAGE = 1;

    /**
     * Number of the default record per page can requested by the client.
     */
    public static final int DEFAULT_RECORDS = 25;

    /**
     * Number of the max records per page can requested by the client.
     */
    public static final int MAX_RECORDS = 100;

    public PaginationRequest() {

    }

    public Integer getCurrentPage() {
        if (currentPage == null || currentPage <= 0) {
            return DEFAULT_PAGE;
        }
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public PageRequest toPageable(Sort sort) {
        return PageRequest.of(getCurrentPage() - 1, getRecordsPerPage(), sort);
    }

    public Integer getRecordsPerPage() {
        if (recordsPerPage == null || recordsPerPage < 1) {
            return DEFAULT_RECORDS;
        } else if (recordsPerPage > MAX_RECORDS) {
            return MAX_RECORDS;
        }
        return recordsPerPage;
    }

    public void setRecordsPerPage(Integer recordsPerPage) {
        this.recordsPerPage = recordsPerPage;
    }
}
