package api.lifeplanner.shared.structures.pagination;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

/**
 * Created at: 12/02/2026
 * Author: Vitor Guimarães TI
 * Description: Class representing optional pagination parameters sent by the client. If not provided, default values will be applied.
 */

public class PaginationRequest {

    private Integer currentPage = 1;
    private Integer recordsPerPage = 25;

    public static final int DEFAULT_PAGE = 1;
    public static final int DEFAULT_RECORDS = 25;
    public static final int MAX_RECORDS = 100;

    public PaginationRequest() { }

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
