package api.lifeplanner.services.sys.tag.webServiceDeleteTag.structures;

import api.lifeplanner.models.entities.modules.sys.Tag;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 25/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Tag
 * Description: HTTP response DTO for DELETE Tag (Sys). Result payload for the Tag delete operation, with the row state before removal.
 */

@JsonPropertyOrder({ "id", "userId", "moduleId", "name", "color", "createdAt", "updatedAt" })
public class ResponseDeleteTag {

    private final Long id;
    private final Long userId;
    private final Long moduleId;
    private final String name;
    private final String color;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public ResponseDeleteTag(Tag tag) {
        this.id = tag.getId();
        this.userId = tag.getUser().getId();
        this.moduleId = tag.getModule() != null ? tag.getModule().getId() : null;
        this.name = tag.getName();
        this.color = tag.getColor();
        this.createdAt = tag.getCreatedAt();
        this.updatedAt = tag.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getModuleId() {
        return moduleId;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
