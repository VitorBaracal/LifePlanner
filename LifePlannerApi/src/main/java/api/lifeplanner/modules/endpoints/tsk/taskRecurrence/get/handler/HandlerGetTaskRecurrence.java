package api.lifeplanner.modules.endpoints.tsk.taskRecurrence.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskRecurrenceDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.get.structures.RequestGetTaskRecurrence;
import api.lifeplanner.modules.endpoints.tsk.taskRecurrence.get.structures.ResponseGetTaskRecurrence;
import api.lifeplanner.modules.filters.tsk.FiltersTaskRecurrence;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 09/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskRecurrence
 * Description: Event handler for GET TaskRecurrence (Tsk) endpoint. Uses {@link FiltersTaskRecurrence} for filter specs.
 */

@Service
public class HandlerGetTaskRecurrence {

    private final TaskRecurrenceDao taskRecurrenceDao;
    private final FiltersTaskRecurrence filtersTaskRecurrence;

    public HandlerGetTaskRecurrence(
        TaskRecurrenceDao taskRecurrenceDao,
        FiltersTaskRecurrence filtersTaskRecurrence
    ) {
        this.taskRecurrenceDao = taskRecurrenceDao;
        this.filtersTaskRecurrence = filtersTaskRecurrence;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTaskRecurrence> execute(RequestGetTaskRecurrence request, User caller) {
        return SpecBuilder.findAll(
            taskRecurrenceDao,
            filtersTaskRecurrence.build(request, caller),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetTaskRecurrence::new);
    }
}
