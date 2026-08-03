package api.lifeplanner.models.structures.filters;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.ValueDeserializer;

import java.util.ArrayList;
import java.util.List;

/**
 * Created at: 03/08/2026
 * Author: Vitor Guimarães TI
 * Description: Deserializes a JSON scalar or array into {@link MultiValue}.
 */

public final class MultiValueDeserializer extends ValueDeserializer<MultiValue<?>> {

    private final JavaType contentType;

    public MultiValueDeserializer() {
        this(null);
    }

    private MultiValueDeserializer(JavaType contentType) {
        this.contentType = contentType;
    }

    @Override
    public ValueDeserializer<?> createContextual(DeserializationContext ctxt, BeanProperty property) {
        if (property == null) {
            return this;
        }
        JavaType wrapperType = property.getType();
        JavaType content = wrapperType.containedType(0);
        if (content == null) {
            return this;
        }
        return new MultiValueDeserializer(content);
    }

    @Override
    public MultiValue<?> deserialize(JsonParser parser, DeserializationContext ctxt) throws JacksonException {
        if (contentType == null) {
            return (MultiValue<?>) ctxt.handleUnexpectedToken(handledType(), parser);
        }

        JsonToken token = parser.currentToken();
        if (token == JsonToken.VALUE_NULL) {
            return null;
        }

        if (token == JsonToken.START_ARRAY) {
            List<Object> items = new ArrayList<>();
            while (parser.nextToken() != JsonToken.END_ARRAY) {
                items.add(ctxt.readValue(parser, contentType));
            }
            if (items.isEmpty()) {
                return null;
            }
            return MultiValue.of(items);
        }

        Object single = ctxt.readValue(parser, contentType);
        return MultiValue.of(single);
    }

    @Override
    public Class<?> handledType() {
        return MultiValue.class;
    }
}
