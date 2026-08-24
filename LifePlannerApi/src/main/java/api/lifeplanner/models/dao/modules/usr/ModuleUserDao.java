package api.lifeplanner.models.dao.modules.usr;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.usr.ModuleUser;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Created at: 05/02/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: ModuleUser
 * Table: usr_module_users
 * Description: DAO for {@link ModuleUser} rows in usr_module_users, with optional {@link Specification} filters.
 */

@Repository
public interface ModuleUserDao extends JpaRepository<ModuleUser, Long>, JpaSpecificationExecutor<ModuleUser> {

    SpecDateAxis<ModuleUser> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    boolean existsByUserIdAndModuleId(Long userId, Long moduleId);

    static Specification<ModuleUser> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<ModuleUser> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<ModuleUser> selectWhereModuleId(Long moduleId) {
        return (root, query, cb) -> cb.equal(root.get("module").get("id"), moduleId);
    }
}
