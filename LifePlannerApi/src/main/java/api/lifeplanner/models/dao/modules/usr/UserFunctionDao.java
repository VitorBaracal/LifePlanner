package api.lifeplanner.models.dao.modules.usr;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.usr.UserFunction;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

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

    Optional<UserFunction> findByUserIdAndFunctionId(Long userId, Long functionId);

    @Query("SELECT COUNT(uf) > 0 FROM UserFunction uf WHERE uf.user.id = :userId AND uf.function.code = :functionCode")
    boolean existsByUserIdAndFunctionCode(@Param("userId") Long userId, @Param("functionCode") String functionCode);

    static Specification<UserFunction> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<UserFunction> selectWhereUserId(Long userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<UserFunction> selectWhereFunctionId(Long functionId) {
        return (root, query, cb) -> cb.equal(root.get("function").get("id"), functionId);
    }

    static Specification<UserFunction> selectWhereFunctionCode(String code) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("function").get("code")), "%" + code.toLowerCase() + "%");
    }

    static Specification<UserFunction> selectWhereFunctionName(String name) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("function").get("name")), "%" + name.toLowerCase() + "%");
    }

    static Specification<UserFunction> selectWhereFunctionEntity(String entity) {
        EnumEntity enumEntity = EnumEntity.valueOf(entity.trim().toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("function").get("entity"), enumEntity);
    }

    static Specification<UserFunction> selectWhereFunctionModule(String module) {
        EnumModules enumModule = EnumModules.valueOf(module.trim().toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("function").get("module"), enumModule);
    }

    static Specification<UserFunction> selectWhereFunctionHttpMethod(String method) {
        EnumHttpMethod httpMethod = EnumHttpMethod.valueOf(method.trim().toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("function").get("httpMethod"), httpMethod);
    }
}
