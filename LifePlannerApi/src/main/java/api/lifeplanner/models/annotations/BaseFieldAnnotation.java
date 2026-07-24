package api.lifeplanner.models.annotations;

import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Annotation to define metadata for each field in API request DTOs.
 */

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface BaseFieldAnnotation {

    /**
     * Field name from EnumTypeField constants.
     * Defines the standardized field name used in the API.
     */
    EnumTypeField fieldName();

    /**
     * Type of the field data (STRING, INTEGER, LONG, DECIMAL, DATE, BOOLEAN, ENUM).
     * Used for type validation and conversion.
     */
    EnumTypeData type();

    /**
     * Enum class used for validation when the field type is ENUM.
     * Defines the allowed values for the field based on the enum constants.
     */
    Class<?> enumClass() default Void.class;

    /**
     * Indicates if the field is required.
     * If true, the field must not be null or empty.
     */
    boolean required() default true;

    /**
     * Maximum length for the field.
     * Defines the maximum number of characters allowed.
     */
    int length() default 0;

    /**
     * Description of the field for documentation purposes.
     * Can be used in API documentation generation and validation error messages.
     */
    String description();
}