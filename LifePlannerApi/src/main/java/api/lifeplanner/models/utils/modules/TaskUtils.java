package api.lifeplanner.models.utils.modules;

import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.tsk.EnumSprintStatus;
import api.lifeplanner.models.exceptions.types.OperationException;

/**
 * Created at: 13/05/2026
 * Author: Vitor Guimarães TI
 * Description: Static utility methods for Task validation and business logic.
 */

public final class TaskUtils {

    private TaskUtils() {
    }

    /**
     * Rejects task create/update when {@code sprint} is {@link EnumSprintStatus#FINISHED}.
     *
     * @throws OperationException OEX00033
     */
    public static void assertSprintAcceptsTaskChanges(Sprint sprint) {
        if (EnumSprintStatus.FINISHED == sprint.getStatus()) {
            throw new OperationException(EnumMessageOperation.OEX00033);
        }
    }
}
