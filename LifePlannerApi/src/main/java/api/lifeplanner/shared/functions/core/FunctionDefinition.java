package api.lifeplanner.shared.functions.core;

import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Description: Immutable catalog definition for a {@link api.lifeplanner.models.entities.modules.sys.Function} row.
 */

public record FunctionDefinition(
    String code,
    String name,
    String description,
    EnumHttpMethod httpMethod,
    EnumEntity entity,
    EnumModules module,
    boolean adminOnly
) { }
