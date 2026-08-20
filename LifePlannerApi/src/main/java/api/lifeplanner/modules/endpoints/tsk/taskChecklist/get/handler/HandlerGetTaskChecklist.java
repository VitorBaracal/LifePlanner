package api.lifeplanner.modules.endpoints.tsk.taskChecklist.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.get.structures.RequestGetTaskChecklist;
import api.lifeplanner.modules.endpoints.tsk.taskChecklist.get.structures.ResponseGetTaskChecklist;
import api.lifeplanner.modules.filters.tsk.FiltersTaskChecklist;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklist
 * Description: Event handler for GET TaskChecklist (Tsk) endpoint. Uses {@link FiltersTaskChecklist} for filter specs.
 */

@Service
public class HandlerGetTaskChecklist {

    private final TaskChecklistDao taskChecklistDao;
    private final FiltersTaskChecklist filtersTaskChecklist;

    public HandlerGetTaskChecklist(
        TaskChecklistDao taskChecklistDao,
        FiltersTaskChecklist filtersTaskChecklist
    ) {
        this.taskChecklistDao = taskChecklistDao;
        this.filtersTaskChecklist = filtersTaskChecklist;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTaskChecklist> execute(RequestGetTaskChecklist request, User caller) {
        return SpecBuilder.findAll(
            taskChecklistDao,
            filtersTaskChecklist.build(request, caller),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetTaskChecklist::new);
    }
}
