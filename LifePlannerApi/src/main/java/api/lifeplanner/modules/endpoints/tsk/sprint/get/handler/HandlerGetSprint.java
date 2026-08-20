package api.lifeplanner.modules.endpoints.tsk.sprint.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.SprintDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.sprint.get.structures.RequestGetSprint;
import api.lifeplanner.modules.endpoints.tsk.sprint.get.structures.ResponseGetSprint;
import api.lifeplanner.modules.filters.tsk.FiltersSprint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 26/04/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: Sprint
 * Description: Event handler for GET Sprint (Tsk) endpoint. Uses {@link FiltersSprint} for filter specs and {@link SprintDao} for pagination.
 */

@Service
public class HandlerGetSprint {

    private final SprintDao sprintDao;
    private final FiltersSprint filtersSprint;

    public HandlerGetSprint(SprintDao sprintDao, FiltersSprint filtersSprint) {
        this.sprintDao = sprintDao;
        this.filtersSprint = filtersSprint;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetSprint> execute(RequestGetSprint request, User caller) {
        return SpecBuilder.findAll(
            sprintDao,
            filtersSprint.build(request, caller),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetSprint::new);
    }
}
