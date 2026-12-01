package api.lifeplanner.modules.endpoints.tsk.taskActivityLog.get.items;

import api.lifeplanner.models.entities.modules.usr.User;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Created at: 30/11/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskActivityLog
 * Description: Actor summary embedded in GET TaskActivityLog responses.
 */

@JsonPropertyOrder({ "id", "name" })
public class ResponseGetTaskActivityLogUserItem {

    private final Long id;
    private final String name;

    public ResponseGetTaskActivityLogUserItem(User user) {
        this.id = user.getId();
        this.name = user.getName();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
