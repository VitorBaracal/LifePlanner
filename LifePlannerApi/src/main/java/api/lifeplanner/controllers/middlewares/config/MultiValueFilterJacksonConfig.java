package api.lifeplanner.controllers.middlewares.config;

import api.lifeplanner.models.structures.filters.MultiValueListDeserializer;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.DeserializationConfig;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.deser.ValueDeserializerModifier;
import tools.jackson.databind.module.SimpleModule;
import tools.jackson.databind.type.CollectionType;

/**
 * Created at: 03/08/2026
 * Author: Vitor Guimarães TI
 * Description: Registers Jackson support so scalar JSON values bind into {@link java.util.List} fields with scalar element types.
 */

@Configuration
public class MultiValueFilterJacksonConfig {

    @Bean
    JsonMapperBuilderCustomizer multiValueFilterCustomizer() {
        return builder -> {
            SimpleModule module = new SimpleModule("MultiValueFilterModule");
            module.setDeserializerModifier(new ValueDeserializerModifier() {
                @Override
                public ValueDeserializer<?> modifyCollectionDeserializer(
                    DeserializationConfig config,
                    CollectionType type,
                    BeanDescription.Supplier beanDesc,
                    ValueDeserializer<?> deserializer
                ) {
                    if (!MultiValueListDeserializer.isScalarElement(type.getContentType())) {
                        return deserializer;
                    }
                    return new MultiValueListDeserializer(deserializer, type);
                }
            });
            builder.addModule(module);
        };
    }
}
