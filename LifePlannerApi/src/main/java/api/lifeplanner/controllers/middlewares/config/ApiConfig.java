package api.lifeplanner.controllers.middlewares.config;

import api.lifeplanner.controllers.middlewares.interceptors.AuthenticationInterceptor;
import api.lifeplanner.controllers.middlewares.interceptors.LoggingInterceptor;
import api.lifeplanner.controllers.middlewares.interceptors.StructureInterceptor;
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
    private final StructureInterceptor structureInterceptor;
    private final LoggingInterceptor loggingInterceptor;

    public ApiConfig(
        AuthenticationInterceptor authenticationInterceptor,
        StructureInterceptor structureInterceptor,
        LoggingInterceptor loggingInterceptor
    ) {
        this.authenticationInterceptor = authenticationInterceptor;
        this.structureInterceptor = structureInterceptor;
        this.loggingInterceptor = loggingInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authenticationInterceptor).addPathPatterns("/**");
        registry.addInterceptor(structureInterceptor).addPathPatterns("/**");
        registry.addInterceptor(loggingInterceptor).addPathPatterns("/**");
    }
}
