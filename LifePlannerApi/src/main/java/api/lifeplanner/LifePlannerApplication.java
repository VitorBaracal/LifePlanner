package api.lifeplanner;

import api.lifeplanner.controllers.middlewares.config.EnvFileLoader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LifePlannerApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(LifePlannerApplication.class);
        application.setDefaultProperties(EnvFileLoader.loadRequired());
        application.run(args);
    }
}
