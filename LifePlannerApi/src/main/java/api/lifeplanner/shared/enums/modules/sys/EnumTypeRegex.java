package api.lifeplanner.shared.enums.modules.sys;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Enum containing regex patterns for system validations.
 */

public enum EnumTypeRegex {

    PASSWORD_REGEX("^(?=.*[A-Z])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$"),
    TIME_STAMP_REGEX("^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}(:\\d{2})?(\\.\\d+)?$");

    private final String pattern;

    EnumTypeRegex(String pattern) {
        this.pattern = pattern;
    }

    public String getPattern() {
        return pattern;
    }
}
