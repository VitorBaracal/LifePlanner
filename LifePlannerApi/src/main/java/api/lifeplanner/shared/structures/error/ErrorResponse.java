package api.lifeplanner.shared.structures.error;

/**
 * Created at: 12/02/2026
 * Author: Vitor Guimarães TI
 * Description: Class representing the standardized error structure returned by the API. This structure is used inside BaseResponse when an operation fails.
 */

public class ErrorResponse {

    private final String code;
    private final String message;

    public ErrorResponse(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String getCode() {
        return code;
    }
}
