package api.lifeplanner.shared.structures.pagination;

import org.springframework.data.domain.Page;

/**
 * Created at: 12/02/2026
 * Author: Vitor Guimarães TI
 * Description: Class representing consistent pagination information for paginated responses.
 */

public class PaginationResponse {

    private final long totalRecords;
    private final int recordsPerPage;
    private final int currentPage;
    private final long totalPages;

    public PaginationResponse(long totalRecords, int recordsPerPage, int currentPage) {
        this.totalRecords = totalRecords;
        this.recordsPerPage = recordsPerPage;
        this.totalPages = calculateTotalPages(totalRecords, recordsPerPage);
        this.currentPage = normalizePage(currentPage);
    }

    public PaginationResponse(long totalRecords, int recordsPerPage, int currentPage, long totalPages) {
        this.totalRecords = totalRecords;
        this.recordsPerPage = recordsPerPage;
        this.totalPages = totalPages;
        this.currentPage = currentPage;
    }

    public static PaginationResponse fromPage(Page<?> page) {
        return new PaginationResponse(
            page.getTotalElements(),
            page.getSize(),
            page.getNumber() + 1
        );
    }

    private long calculateTotalPages(long totalRecords, int recordsPerPage) {
        if (totalRecords == 0) return 0;
        return (long) Math.ceil((double) totalRecords / recordsPerPage);
    }

    private int normalizePage(int requestedPage) {
        if (totalPages == 0) return 1;
        if (requestedPage < 1) return 1;
        if (requestedPage > totalPages) return (int) totalPages;
        return requestedPage;
    }

    public long getTotalRecords() {
        return totalRecords;
    }

    public int getRecordsPerPage() {
        return recordsPerPage;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public long getTotalPages() {
        return totalPages;
    }
}
