package api.lifeplanner.models.exceptions.base;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Abstract base class for all system exceptions. Extends RuntimeException and provides common attributes (code, message, httpStatus).
 */

public class BaseException extends RuntimeException {

    private final String code;

    public BaseException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}