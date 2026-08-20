package api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.get.handler;

import api.lifeplanner.models.dao.builder.SpecBuilder;
import api.lifeplanner.models.dao.modules.tsk.TaskChecklistItemDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.get.structures.RequestGetTaskChecklistItem;
import api.lifeplanner.modules.endpoints.tsk.taskChecklistItem.get.structures.ResponseGetTaskChecklistItem;
import api.lifeplanner.modules.filters.tsk.FiltersTaskChecklistItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Created at: 17/08/2026
 * Author: Vitor Guimarães TI
 * Module: Tsk
 * Entity: TaskChecklistItem
 * Description: Event handler for GET TaskChecklistItem (Tsk) endpoint. Uses {@link FiltersTaskChecklistItem} for filter specs.
 */

@Service
public class HandlerGetTaskChecklistItem {

    private final TaskChecklistItemDao taskChecklistItemDao;
    private final FiltersTaskChecklistItem filtersTaskChecklistItem;

    public HandlerGetTaskChecklistItem(
        TaskChecklistItemDao taskChecklistItemDao,
        FiltersTaskChecklistItem filtersTaskChecklistItem
    ) {
        this.taskChecklistItemDao = taskChecklistItemDao;
        this.filtersTaskChecklistItem = filtersTaskChecklistItem;
    }

    @Transactional(readOnly = true)
    public Page<ResponseGetTaskChecklistItem> execute(RequestGetTaskChecklistItem request, User caller) {
        return SpecBuilder.findAll(
            taskChecklistItemDao,
            filtersTaskChecklistItem.build(request, caller),
            request.getPagination(),
            Sort.by("id").ascending()
        ).map(ResponseGetTaskChecklistItem::new);
    }
}
