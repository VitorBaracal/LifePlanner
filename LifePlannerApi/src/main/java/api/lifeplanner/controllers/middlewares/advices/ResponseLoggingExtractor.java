package api.lifeplanner.controllers.middlewares.advices;

import api.lifeplanner.shared.structures.base.BaseResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.List;

/**
 * Created at: 27/03/2026
 * Author: Vitor Guimarães TI
 * Description: Intercepts API responses to extract the related entity ID from the response body and store it in the request context for logging purposes.
 */

@RestControllerAdvice
public class ResponseLoggingExtractor implements ResponseBodyAdvice<Object> {

    private final HttpServletRequest request;

    public ResponseLoggingExtractor(HttpServletRequest request) {
        this.request = request;
    }

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    /**
     * Extracts related entity id from response body and stores it in request context.
     */
    @Override
    public Object beforeBodyWrite(
        Object body,
        MethodParameter returnType,
        MediaType selectedContentType,
        Class<? extends HttpMessageConverter<?>> selectedConverterType,
        ServerHttpRequest requestData,
        ServerHttpResponse responseData
    ) {

        if (body instanceof BaseResponse<?> response) {

            Object data = response.getData();

            if (!(data instanceof List<?> list) || list.isEmpty()) {
                return body;
            }

            try {
                Object firstItem = list.get(0);

                var method = firstItem.getClass().getMethod("getId");
                Object id = method.invoke(firstItem);

                if (id instanceof Long) {
                    request.setAttribute("relatedId", id);
                }

            } catch (Exception ignored) { }
        }

        return body;
    }
}
