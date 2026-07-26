package api.lifeplanner.models.enums.messages.exceptions;

import java.util.Arrays;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Enum containing error messages for FailureException (user input errors and validation failures).
 */

public enum EnumMessageFailure {

    FEX00000("FEX00000", "Internal server error."),
    FEX00004("FEX00004", "Request body is empty or JSON format is invalid."),
    FEX00005("FEX00005", "Environment file '.env' not found. Create LifePlannerApi/.env with datasource settings."),
    FEX00006("FEX00006", "Failed to read environment file '%s'."),
    FEX00020("FEX00020", "Field '%s' must not be empty."),
    FEX00021("FEX00021", "Field '%s' must have a maximum size of '%d'."),
    FEX00022("FEX00022", "Field '%s' must be '%s'."),
    FEX00023("FEX00023", "Invalid timestamp format for field '%s'."),
    FEX00024("FEX00024", "The date entered in the field '%s' does not exist."),
    FEX00025("FEX00025", "The field '%s' must contain one of: %s."),
    FEX00026("FEX00026", "Field '%s' must not be an empty list."),

    FEX00050("FEX00050", "Invalid password format. The password must contain at least 8 characters, including uppercase, lowercase, number, and special symbol."),
    FEX00051("FEX00051", "The cpf must have 11 numbers."),
    FEX00052("FEX00052", "The cpf is not valid."),
    FEX00053("FEX00053", "The cnpj must have 14 numbers."),
    FEX00054("FEX00054", "The cnpj is not valid.");

    private final String code;
    private final String template;

    EnumMessageFailure(String code, String template) {
        this.code = code;
        this.template = template;
    }

    public String getCode() {
        return code;
    }

    public String format(Object... params) {
        return String.format(template, params);
    }

    public static EnumMessageFailure fromCode(String code) {
        return Arrays.stream(values())
            .filter(message -> message.code.equals(code))
            .findFirst()
            .orElse(FEX00000);
    }
}
