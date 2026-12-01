package api.lifeplanner.shared.utils.modules;

/**
 * Created at: 22/11/2026
 * Author: Vitor Guimarães TI
 * Description: Single field diff entry persisted inside {@code tsk_task_activity_logs.changes}.
 */

public class FieldChange {

    private String field;
    private String oldValue;
    private String newValue;

    public FieldChange() { }

    public FieldChange(String field, String oldValue, String newValue) {
        this.field = field;
        this.oldValue = oldValue;
        this.newValue = newValue;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getOldValue() {
        return oldValue;
    }

    public void setOldValue(String oldValue) {
        this.oldValue = oldValue;
    }

    public String getNewValue() {
        return newValue;
    }

    public void setNewValue(String newValue) {
        this.newValue = newValue;
    }
}
