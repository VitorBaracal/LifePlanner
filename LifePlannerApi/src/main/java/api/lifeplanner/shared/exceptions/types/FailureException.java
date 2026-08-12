package api.lifeplanner.shared.exceptions.types;

import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.shared.exceptions.base.BaseException;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Exception for user input errors and validation failures. Used when fields are invalid, empty, or have incorrect format.
 */

public class FailureException extends BaseException {

    public FailureException(String code, Object... params) {
        super(
            resolve(code).getCode(),
            resolve(code).format(params)
        );
    }

    public FailureException(EnumMessageFailure messageEnum, Object... params) {
        super(
            messageEnum.getCode(),
            messageEnum.format(params)
        );
    }

    private static EnumMessageFailure resolve(String code) {
        return EnumMessageFailure.fromCode(code);
    }
}
