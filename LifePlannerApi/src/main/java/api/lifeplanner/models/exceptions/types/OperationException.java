package api.lifeplanner.models.exceptions.types;

import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.exceptions.base.BaseException;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Exception for invalid operations and business rule violations. Used when an action is not allowed or violates system rules.
 */

public class OperationException extends BaseException {

    public OperationException(String code, Object... params) {
        super(
                resolve(code).getCode(),
                resolve(code).format(params)
        );
    }

    public OperationException(EnumMessageOperation messageEnum, Object... params) {
        super(
                messageEnum.getCode(),
                messageEnum.format(params)
        );
    }

    private static EnumMessageOperation resolve(String code) {
        return EnumMessageOperation.fromCode(code);
    }
}