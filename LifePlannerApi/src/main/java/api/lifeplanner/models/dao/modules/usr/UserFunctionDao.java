package api.lifeplanner.models.dao.modules.usr;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.usr.UserFunction;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Module: Usr
 * Entity: UserFunction
 * Table: usr_user_functions
 * Description: DAO for {@link UserFunction} rows in usr_user_functions, with optional {@link Specification} filters.
 */

@Repository
public interface UserFunctionDao extends JpaRepository<UserFunction, Long>, JpaSpecificationExecutor<UserFunction> {

    SpecDateAxis<UserFunction> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    boolean existsByUserIdAndFunctionId(Long userId, Long functionId);

    static Specification<UserFunction> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<UserFunction> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<UserFunction> selectWhereFunctionId(Long functionId) {
        return (root, query, cb) -> cb.equal(root.get("function").get("id"), functionId);
    }
}
