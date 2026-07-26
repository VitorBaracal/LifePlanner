package api.lifeplanner.models.annotations;

import api.lifeplanner.models.enums.api.EnumFieldVisibility;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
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
     */
    EnumTypeField fieldName();

    /**
     * Type of the field data. Used for type validation and conversion.
     */
    EnumTypeData type();

    /**
     * Enum class used for validation when the field type is ENUM.
     */
    Class<?> enumClass() default Void.class;

    /**
     * Indicates if the field is required.
     */
    boolean required() default true;

    /**
     * Maximum length for the field.
     */
    int length() default 0;

    /**
     * Description of the field for documentation purposes.
     */
    String description();

    /**
     * Who should see this field when {@code ?structure=true} is used (introspection).
     * Does not change runtime validation; default is {@link EnumFieldVisibility#ALL}.
     */
    EnumFieldVisibility visibility() default EnumFieldVisibility.ALL;
}
