package api.lifeplanner.controllers.middlewares.config;

import api.lifeplanner.controllers.middlewares.interceptors.AuthenticationInterceptor;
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

    public ApiConfig(
        AuthenticationInterceptor authenticationInterceptor,
        StructureInterceptor structureInterceptor
    ) {
        this.authenticationInterceptor = authenticationInterceptor;
        this.structureInterceptor = structureInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authenticationInterceptor).addPathPatterns("/**");
        registry.addInterceptor(structureInterceptor).addPathPatterns("/**");
    }
}
