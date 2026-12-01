package api.lifeplanner.shared.enums.modules.tsk;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Description: Business actions recorded in {@code tsk_task_activity_logs.action}.
 */

public enum EnumTaskActivityAction {

    CREATED,
    UPDATED,
    STATUS_CHANGED,
    PRIORITY_CHANGED,
    FINISHED,
    ATTACHMENT_ADDED,
    NOTE_ADDED,
    CHECKPOINT_STARTED,
    CHECKPOINT_ENDED
}
