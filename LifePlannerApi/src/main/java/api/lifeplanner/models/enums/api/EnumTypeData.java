package api.lifeplanner.models.enums.api;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Enum responsible for defining standardized data types.
 */

public enum EnumTypeData {

    INTEGER,
    DECIMAL,
    BOOLEAN,
    STRING,
    ARRAY,
    ENUM,
    LONG,
    DATE,
    TIMESTAMP;

    /**
     * Types that accept a scalar or a typed list of scalars for OR filters on GET endpoints.
     * {@link #ARRAY}, {@link #DATE} and {@link #TIMESTAMP} are excluded.
     */
    public boolean supportsMultiValue() {
        return this == INTEGER
            || this == DECIMAL
            || this == BOOLEAN
            || this == STRING
            || this == ENUM
            || this == LONG;
    }
}
