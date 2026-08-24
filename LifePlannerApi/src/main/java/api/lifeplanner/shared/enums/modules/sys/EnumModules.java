package api.lifeplanner.shared.enums.modules.sys;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Description: Product modules whose API functions are controlled via {@link api.lifeplanner.models.entities.modules.sys.Function}.
 * Other areas (e.g. Usr) rely on plan/role rules instead of function grants.
 */

public enum EnumModules {

    TSK,
    FIN,
    TRV
}
