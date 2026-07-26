package api.lifeplanner.models.enums.messages.exceptions;

import java.util.Arrays;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Enum containing error messages for OperationException (business rule violations and invalid operations).
 */

public enum EnumMessageOperation {

    OEX00000("OEX00000", "Generic operation error.");

    private final String code;
    private final String template;

    EnumMessageOperation(String code, String template) {
        this.code = code;
        this.template = template;
    }

    public String getCode() {
        return code;
    }

    public String format(Object... params) {
        return String.format(template, params);
    }

    public static EnumMessageOperation fromCode(String code) {
        return Arrays.stream(values())
            .filter(message -> message.code.equals(code))
            .findFirst()
            .orElse(OEX00000);
    }
}
