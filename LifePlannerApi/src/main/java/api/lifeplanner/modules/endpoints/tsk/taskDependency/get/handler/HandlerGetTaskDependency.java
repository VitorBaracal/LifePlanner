package api.lifeplanner.modules.endpoints.tsk.taskDependency.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskDependencyDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.taskDependency.get.structures.RequestGetTaskDependency;
import api.lifeplanner.modules.endpoints.tsk.taskDependency.get.structures.ResponseGetTaskDependency;
import api.lifeplanner.modules.filters.tsk.FiltersTaskDependency;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskDependency
 * Description: Event handler for GET TaskDependency (Tsk) endpoint. Uses {@link FiltersTaskDependency} for filter specs.
 */

@Service
public class HandlerGetTaskDependency {

    private final TaskDependencyDao taskDependencyDao;
    private final FiltersTaskDependency filtersTaskDependency;

    public HandlerGetTaskDependency(
        TaskDependencyDao taskDependencyDao,
        FiltersTaskDependency filtersTaskDependency
    ) {
        this.taskDependencyDao = taskDependencyDao;
        this.filtersTaskDependency = filtersTaskDependency;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTaskDependency> execute(RequestGetTaskDependency request, User caller) {
        return SpecBuilder.findAll(
            taskDependencyDao,
            filtersTaskDependency.build(request, caller),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetTaskDependency::new);
    }
}
