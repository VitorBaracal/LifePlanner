package api.lifeplanner.shared.structures.filters;

import api.lifeplanner.shared.annotations.BaseFieldAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeData;
import api.lifeplanner.shared.enums.api.EnumTypeField;
import api.lifeplanner.shared.structures.base.BaseRequest;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Description: Optional date filters shared by GET list request DTOs (created/updated range and last-N-days). Subclasses add entity-specific filters; {@link BaseRequest#validate()} walks the class hierarchy.
 */

public abstract class BaseFilters extends BaseRequest {

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CREATED_AT,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional minimum created_at (ISO 8601); ignored if createdFrom/createdTo or createdLastDays is set."
    )
    private String createdAt;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CREATED_FROM,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional lower bound for created_at (ISO 8601); use with createdTo or alone."
    )
    private String createdFrom;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CREATED_TO,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional upper bound for created_at (ISO 8601); use with createdFrom or alone."
    )
    private String createdTo;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.CREATED_LAST_DAYS,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 4,
        description = "Optional rows created on or after start of day (today minus N days); ignored if createdFrom or createdTo is set."
    )
    private Integer createdLastDays;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.UPDATED_AT,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional minimum updated_at (ISO 8601); ignored if updatedFrom/updatedTo or updatedLastDays is set."
    )
    private String updatedAt;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.UPDATED_FROM,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional lower bound for updated_at (ISO 8601); use with updatedTo or alone."
    )
    private String updatedFrom;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.UPDATED_TO,
        type = EnumTypeData.TIMESTAMP,
        required = false,
        length = 26,
        description = "Optional upper bound for updated_at (ISO 8601); use with updatedFrom or alone."
    )
    private String updatedTo;

    @BaseFieldAnnotation(
        fieldName = EnumTypeField.UPDATED_LAST_DAYS,
        type = EnumTypeData.INTEGER,
        required = false,
        length = 4,
        description = "Optional rows updated on or after start of day (today minus N days); ignored if updatedFrom or updatedTo is set."
    )
    private Integer updatedLastDays;

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatedFrom() {
        return createdFrom;
    }

    public void setCreatedFrom(String createdFrom) {
        this.createdFrom = createdFrom;
    }

    public String getCreatedTo() {
        return createdTo;
    }

    public void setCreatedTo(String createdTo) {
        this.createdTo = createdTo;
    }

    public Integer getCreatedLastDays() {
        return createdLastDays;
    }

    public void setCreatedLastDays(Integer createdLastDays) {
        this.createdLastDays = createdLastDays;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getUpdatedFrom() {
        return updatedFrom;
    }

    public void setUpdatedFrom(String updatedFrom) {
        this.updatedFrom = updatedFrom;
    }

    public String getUpdatedTo() {
        return updatedTo;
    }

    public void setUpdatedTo(String updatedTo) {
        this.updatedTo = updatedTo;
    }

    public Integer getUpdatedLastDays() {
        return updatedLastDays;
    }

    public void setUpdatedLastDays(Integer updatedLastDays) {
        this.updatedLastDays = updatedLastDays;
    }
}
