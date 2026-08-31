package api.lifeplanner.shared.annotations;

import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Description: Declares one function catalog entry on a mapper field, aligned with {@link BaseFieldAnnotation} usage style.
 */

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface FunctionAnnotation {

    /**
     * Full API path from {@link api.lifeplanner.shared.enums.api.EnumTypeEndpoint} constants.
     */
    String endpoint();

    /**
     * HTTP verb exposed by the endpoint.
     */
    EnumHttpMethod httpMethod();

    /**
     * Resource entity within the module (e.g. {@link EnumEntity#TASK}).
     */
    EnumEntity entity();

    /**
     * Display name for admin/catalog views.
     */
    String name();

    /**
     * Human-readable description of the permission.
     */
    String description();

    /**
     * When {@code true}, only ADMIN may invoke the endpoint ({@code UserFunction} grants are ignored).
     * When {@code false} (default), access follows {@code UserFunction} grants (ADMIN still bypasses).
     */
    boolean adminOnly() default false;
}
