package api.lifeplanner.models.structures.pagination;

import org.springframework.data.domain.Page;

/**
 * Created at: 12/02/2026
 * Author: Vitor Guimarães TI
 * Description: Class representing consistent pagination information for paginated responses.
 */

public class PaginationResponse {

    /**
     * Total number of records available in the data source.
     */
    private final long totalRecords;

    /**
     * Number of records returned per page.
     */
    private final int recordsPerPage;

    /**
     * Current page number being returned in the response.
     */
    private final int currentPage;

    /**
     * Total number of pages calculated based on totalRecords and recordsPerPage.
     */
    private final long totalPages;

    /**
     * Main constructor used when pagination values are provided.
     */
    public PaginationResponse(long totalRecords, int recordsPerPage, int currentPage) {
        this.totalRecords = totalRecords;
        this.recordsPerPage = recordsPerPage;
        this.totalPages = calculateTotalPages(totalRecords, recordsPerPage);
        this.currentPage = normalizePage(currentPage);
    }

    /**
     * Secondary constructor used in specifics endpoints responses.
     */
    public PaginationResponse(long totalRecords, int recordsPerPage, int currentPage, long totalPages) {
        this.totalRecords = totalRecords;
        this.recordsPerPage = recordsPerPage;
        this.totalPages = totalPages;
        this.currentPage = currentPage;
    }

    /**
     * Factory method for creating PaginationResponse from Spring Page object.
     */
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
