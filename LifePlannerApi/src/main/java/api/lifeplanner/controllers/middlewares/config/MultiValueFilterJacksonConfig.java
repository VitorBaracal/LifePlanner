package api.lifeplanner.controllers.middlewares.config;

import api.lifeplanner.shared.structures.filters.MultiValue;
import api.lifeplanner.shared.structures.filters.MultiValueDeserializer;
import api.lifeplanner.shared.structures.filters.MultiValueListDeserializer;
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
 * Description: Registers Jackson support for {@link MultiValue} filters and scalar-or-array {@link java.util.List} binding.
 */

@Configuration
public class MultiValueFilterJacksonConfig {

    @Bean
    JsonMapperBuilderCustomizer multiValueFilterCustomizer() {
        return builder -> {
            SimpleModule module = new SimpleModule("MultiValueFilterModule");
            module.addDeserializer(MultiValue.class, new MultiValueDeserializer());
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
