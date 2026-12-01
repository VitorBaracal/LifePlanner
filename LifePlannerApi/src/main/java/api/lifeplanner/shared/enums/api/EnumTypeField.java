package api.lifeplanner.shared.enums.api;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Description: Enum responsible for containing field names shared by the API structure.
 */

public enum EnumTypeField {

    ID("id"),
    NAME("name"),
    USERNAME("username"),
    EMAIL("email"),
    CPF("cpf"),
    CNPJ("cnpj"),
    PASSWORD("password"),
    STATUS("status"),
    ROLE("role"),
    PLAN("plan"),
    USER("user"),
    MODULE("module"),
    MODULES("modules"),
    GROUP("group"),
    COLOR("color"),
    DESCRIPTION("description"),
    PRIORITY("priority"),
    START_DATE("startDate"),
    DUE_DATE("dueDate"),
    COMPLETED_AT("completedAt"),
    TITLE("title"),
    SPRINT("sprint"),
    TASK("task"),
    TAG("tag"),
    TYPE("type"),
    ORIGIN_TASK("originTask"),
    TARGET_TASK("targetTask"),
    MOTHER_TASK("motherTask"),
    INTERVAL_UNIT("intervalUnit"),
    INTERVAL_VALUE("intervalValue"),
    ENDS_AT("endsAt"),
    INCLUDE_CHILDREN("includeChildren"),
    HORIZON("horizon"),
    POSITION("position"),
    CHECKLIST("checklist"),
    CHECKED("checked"),
    ACTIVE("active"),
    ENDPOINT("endpoint"),
    METHOD("method"),
    STATUS_CODE("statusCode"),
    DURATION("duration"),
    RELATED("related"),
    IP("ip"),
    ERROR_CODE("errorCode"),
    CREATED_AT("createdAt"),
    CREATED_FROM("createdFrom"),
    CREATED_TO("createdTo"),
    CREATED_LAST_DAYS("createdLastDays"),
    UPDATED_AT("updatedAt"),
    UPDATED_FROM("updatedFrom"),
    UPDATED_TO("updatedTo"),
    UPDATED_LAST_DAYS("updatedLastDays"),
    CODE("code"),
    ENTITY("entity"),
    FUNCTION("function"),
    FUNCTIONS("functions"),
    ACTION("action"),
    OBJECT_ID("objectId"),
    CHANGES("changes"),
    CONTEXT("context");

    private final String value;

    EnumTypeField(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
