package api.lifeplanner.shared.annotations;

import api.lifeplanner.shared.enums.modules.sys.EnumModules;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Description: Marks a function catalog mapper class and its product module scope.
 */

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ModuleAnnotation {

    /**
     * Product module whose endpoints are declared in this mapper.
     */
    EnumModules module();
}
