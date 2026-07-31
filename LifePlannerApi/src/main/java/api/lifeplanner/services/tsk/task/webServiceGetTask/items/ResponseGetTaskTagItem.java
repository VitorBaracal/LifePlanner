package api.lifeplanner.services.tsk.task.webServiceGetTask.items;

import api.lifeplanner.models.entities.modules.sys.Tag;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Created at: 16/05/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Task
 * Description: Tag summary embedded in GET Task (Tsk) responses for tags linked via tsk_task_tags.
 */

@JsonPropertyOrder({ "tagId", "name", "color" })
public class ResponseGetTaskTagItem {

    private final Long tagId;
    private final String name;
    private final String color;

    public ResponseGetTaskTagItem(Tag tag) {
        this.tagId = tag.getId();
        this.name = tag.getName();
        this.color = tag.getColor();
    }

    public Long getTagId() {
        return tagId;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }
}
