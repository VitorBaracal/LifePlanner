package api.lifeplanner.middlewares.config;

import api.lifeplanner.middlewares.interceptors.AuthenticationInterceptor;
import api.lifeplanner.middlewares.interceptors.FunctionPermissionInterceptor;
import api.lifeplanner.middlewares.interceptors.LoggingInterceptor;
import api.lifeplanner.middlewares.interceptors.StructureInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Created at: 22/02/2026
 * Author: Vitor Guimarães TI
 * Description: Registers application interceptors.
 */

@Configuration
public class ApiConfig implements WebMvcConfigurer {

    private final AuthenticationInterceptor authenticationInterceptor;
    private final FunctionPermissionInterceptor functionPermissionInterceptor;
    private final StructureInterceptor structureInterceptor;
    private final LoggingInterceptor loggingInterceptor;

    public ApiConfig(
        AuthenticationInterceptor authenticationInterceptor,
        FunctionPermissionInterceptor functionPermissionInterceptor,
        StructureInterceptor structureInterceptor,
        LoggingInterceptor loggingInterceptor
    ) {
        this.authenticationInterceptor = authenticationInterceptor;
        this.functionPermissionInterceptor = functionPermissionInterceptor;
        this.structureInterceptor = structureInterceptor;
        this.loggingInterceptor = loggingInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authenticationInterceptor).addPathPatterns("/**");
        registry.addInterceptor(functionPermissionInterceptor).addPathPatterns("/**");
        registry.addInterceptor(structureInterceptor).addPathPatterns("/**");
        registry.addInterceptor(loggingInterceptor).addPathPatterns("/**");
    }
}
