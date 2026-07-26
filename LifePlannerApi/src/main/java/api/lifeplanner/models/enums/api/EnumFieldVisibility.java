package api.lifeplanner.models.enums.api;

import api.lifeplanner.models.enums.modules.usr.EnumUserRole;

/**
 * Created at: 29/04/2026
 * Author: Vitor Guimarães TI
 * Description: Enum responsible for controlling which callers see a field in {@code ?structure=true} introspection.
 */

public enum EnumFieldVisibility {

    ALL,
    ADMIN_ONLY,
    USER_ONLY;

    /**
     * Whether this field should appear for the given viewer role ({@code null} viewer hides non-ALL fields).
     */
    public boolean visibleFor(EnumUserRole viewerRole) {
        if (this == ALL) {
            return true;
        }
        if (viewerRole == null) {
            return false;
        }
        if (this == ADMIN_ONLY) {
            return viewerRole == EnumUserRole.ADMIN;
        }
        if (this == USER_ONLY) {
            return viewerRole != EnumUserRole.ADMIN;
        }
        return true;
    }
}
