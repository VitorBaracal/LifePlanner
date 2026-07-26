package api.lifeplanner.models.enums.messages.exceptions;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Enum containing error messages for DataAccessException (database access errors and SQL failures).
 */

public enum EnumMessageSql {

    SQL00001("Table not found");

    private final String value;

    EnumMessageSql(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
