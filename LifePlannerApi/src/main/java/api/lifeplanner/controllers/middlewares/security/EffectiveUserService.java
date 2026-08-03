package api.lifeplanner.controllers.middlewares.security;

import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.sys.Tag;
import api.lifeplanner.models.entities.modules.tsk.Sprint;
import api.lifeplanner.models.entities.modules.tsk.Task;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.models.enums.modules.usr.EnumUserRole;
import api.lifeplanner.models.exceptions.types.OperationException;
import api.lifeplanner.models.structures.filters.MultiValue;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created at: 19/04/2026
 * Author: Vitor Guimarães TI
 * Description: Resolves which {@link User} owns a resource and enforces access for non-admin callers. Authenticated user comes from JWT or header {@code api} ({@code request} attribute {@code user}).
 */

@Service
public class EffectiveUserService {

    private final UserDao userDao;

    public EffectiveUserService(UserDao userDao) {
        this.userDao = userDao;
    }

    /**
     * Owner for create/update targeting another account: ADMIN may pass {@code optionalUserIdFromBody};
     * any other role always gets {@code caller}.
     */
    public User resolveOwner(User caller, Long optionalUserIdFromBody) {
        if (caller.getRole() == EnumUserRole.ADMIN && optionalUserIdFromBody != null) {
            return userDao.findById(optionalUserIdFromBody)
                .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00004));
        }
        return caller;
    }

    /**
     * Optional filter user id for listings: non-admin is always scoped to {@code caller.getId()};
     * ADMIN may pass {@code optionalUserIdFromRequest} or {@code null} to list across all users.
     */
    public Long resolveListFilterUserId(User caller, Long optionalUserIdFromRequest) {
        List<Long> resolved = resolveListFilterUserIds(
            caller,
            optionalUserIdFromRequest == null ? null : List.of(optionalUserIdFromRequest)
        );
        return resolved == null || resolved.isEmpty() ? null : resolved.get(0);
    }

    /**
     * Optional multi-value filter user ids for listings: non-admin is always scoped to {@code caller.getId()};
     * ADMIN may pass a list or {@code null}/empty to list across all users.
     */
    public List<Long> resolveListFilterUserIds(User caller, List<Long> optionalUserIdsFromRequest) {
        if (caller.getRole() != EnumUserRole.ADMIN) {
            return List.of(caller.getId());
        }
        if (optionalUserIdsFromRequest == null || optionalUserIdsFromRequest.isEmpty()) {
            return null;
        }
        return optionalUserIdsFromRequest;
    }

    /**
     * Same as {@link #resolveListFilterUserIds(User, List)} using {@link MultiValue}.
     */
    public MultiValue<Long> resolveListFilterUserIds(User caller, MultiValue<Long> optionalUserIdsFromRequest) {
        List<Long> resolved = resolveListFilterUserIds(
            caller,
            optionalUserIdsFromRequest == null ? null : optionalUserIdsFromRequest.values()
        );
        return resolved == null || resolved.isEmpty() ? null : MultiValue.of(resolved);
    }

    /**
     * Ensures the caller may modify or delete the tag: ADMIN unrestricted; USER only own rows.
     */
    public void assertTagAccess(User caller, Tag tag) {
        if (caller.getRole() == EnumUserRole.ADMIN) {
            return;
        }
        if (!tag.getUser().getId().equals(caller.getId())) {
            throw new OperationException(EnumMessageOperation.OEX00010);
        }
    }

    /**
     * Ensures the caller may modify or delete the sprint: ADMIN unrestricted; USER only own rows.
     */
    public void assertSprintAccess(User caller, Sprint sprint) {
        if (caller.getRole() == EnumUserRole.ADMIN) {
            return;
        }
        if (!sprint.getUser().getId().equals(caller.getId())) {
            throw new OperationException(EnumMessageOperation.OEX00012);
        }
    }

    /**
     * Ensures the caller may modify or delete the task: ADMIN unrestricted; USER only when {@code task.user} matches {@code caller}.
     */
    public void assertTaskAccess(User caller, Task task) {
        if (caller.getRole() == EnumUserRole.ADMIN) {
            return;
        }
        if (!task.getUser().getId().equals(caller.getId())) {
            throw new OperationException(EnumMessageOperation.OEX00035);
        }
    }
}
