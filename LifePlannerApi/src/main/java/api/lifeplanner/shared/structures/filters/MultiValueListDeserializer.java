package api.lifeplanner.shared.structures.filters;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.type.CollectionType;

import java.util.ArrayList;
import java.util.List;

/**
 * Created at: 03/08/2026
 * Author: Vitor Guimarães TI
 * Description: Deserializes a JSON scalar or array into a {@link List} of scalar elements (for multi-value GET filters).
 */

public final class MultiValueListDeserializer extends ValueDeserializer<Object> {

    private final ValueDeserializer<Object> collectionDeserializer;
    private final JavaType contentType;

    @SuppressWarnings("unchecked")
    public MultiValueListDeserializer(ValueDeserializer<?> collectionDeserializer, CollectionType collectionType) {
        this.collectionDeserializer = (ValueDeserializer<Object>) collectionDeserializer;
        this.contentType = collectionType.getContentType();
    }

    @Override
    public ValueDeserializer<?> createContextual(DeserializationContext ctxt, BeanProperty property) {
        ValueDeserializer<?> contextual = collectionDeserializer.createContextual(ctxt, property);
        if (contextual == collectionDeserializer) {
            return this;
        }
        JavaType type = property != null ? property.getType() : null;
        if (!(type instanceof CollectionType collectionType)) {
            return contextual;
        }
        return new MultiValueListDeserializer(contextual, collectionType);
    }

    @Override
    public Object deserialize(JsonParser parser, DeserializationContext ctxt) throws JacksonException {
        JsonToken token = parser.currentToken();
        if (token == JsonToken.START_ARRAY || token == JsonToken.VALUE_NULL) {
            return collectionDeserializer.deserialize(parser, ctxt);
        }

        Object element = ctxt.readValue(parser, contentType);
        List<Object> list = new ArrayList<>(1);
        list.add(element);
        return list;
    }

    @Override
    public Object getNullValue(DeserializationContext ctxt) {
        return collectionDeserializer.getNullValue(ctxt);
    }

    public static boolean isScalarElement(JavaType contentType) {
        if (contentType == null) {
            return false;
        }
        if (contentType.isPrimitive() || contentType.isEnumType()) {
            return true;
        }
        Class<?> raw = contentType.getRawClass();
        return raw == String.class
            || Number.class.isAssignableFrom(raw)
            || raw == Boolean.class;
    }
}
