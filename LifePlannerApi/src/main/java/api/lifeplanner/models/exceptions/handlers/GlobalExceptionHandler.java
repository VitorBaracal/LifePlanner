package api.lifeplanner.models.exceptions.handlers;

import api.lifeplanner.models.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.models.exceptions.types.FailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import api.lifeplanner.models.exceptions.base.BaseException;
import api.lifeplanner.models.structures.base.BaseResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created at: 12/02/2026
 * Author: Vitor Guimarães TI
 * Description: Global exception handler class that converts custom exceptions into standardized API responses.
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Exception handler for failure and operation exceptions handled.
     * Returns HTTP 400 (Bad Request)
     */
    @ExceptionHandler(BaseException.class)
    public ResponseEntity<BaseResponse<Void>> handleBaseException(BaseException e, HttpServletRequest request) {

        request.setAttribute("errorCode", e.getCode());

        return ResponseEntity.badRequest().body(
                BaseResponse.failure(
                        e.getCode(),
                        e.getMessage()
                )
        );
    }

    /**
     * Exception handler for development unhandled exceptions.
     * Returns HTTP 500 (Internal Server Error)
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse<Void>> handleUnhandledException(Exception e, HttpServletRequest request) {

        EnumMessageFailure failure = EnumMessageFailure.FEX00000;
        request.setAttribute("errorCode", failure.getCode());
        LOGGER.error(
            "Unexpected error at [{} {}]",
            request.getMethod(),
            request.getRequestURI(),
            e
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                BaseResponse.failure(
                        failure.getCode(),
                        failure.format()
                )
        );
    }

    /**
     * Exception handler for empty or malformed request body.
     * Returns HTTP 400 (Bad Request)
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<BaseResponse<Void>> handleEmptyBody(HttpMessageNotReadableException e, HttpServletRequest request) {

        FailureException failure = new FailureException(EnumMessageFailure.FEX00004);

        request.setAttribute("errorCode", failure.getCode());

        return ResponseEntity.badRequest().body(
                BaseResponse.failure(
                        failure.getCode(),
                        failure.getMessage()
                )
        );
    }
}
