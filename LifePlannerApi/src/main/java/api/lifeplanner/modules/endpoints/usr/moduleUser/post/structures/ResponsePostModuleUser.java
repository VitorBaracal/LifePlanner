package api.lifeplanner.modules.endpoints.usr.moduleUser.post.structures;

import api.lifeplanner.models.entities.modules.usr.ModuleUser;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Description: HTTP response DTO for POST ModuleUser (Usr). Result payload for the ModuleUser create operation.
 */

@JsonPropertyOrder({ "id", "user", "module", "moduleCode", "moduleName", "createdAt" })
public class ResponsePostModuleUser {

    private final Long id;
    private final Long user;
    private final Long module;
    private final String moduleCode;
    private final String moduleName;
    private final LocalDateTime createdAt;

    public ResponsePostModuleUser(ModuleUser moduleUser) {
        this.id = moduleUser.getId();
        this.user = moduleUser.getUser().getId();
        this.module = moduleUser.getModule().getId();
        this.moduleCode = moduleUser.getModule().getCode();
        this.moduleName = moduleUser.getModule().getName();
        this.createdAt = moduleUser.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getUser() {
        return user;
    }

    public Long getModule() {
        return module;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public String getModuleName() {
        return moduleName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
