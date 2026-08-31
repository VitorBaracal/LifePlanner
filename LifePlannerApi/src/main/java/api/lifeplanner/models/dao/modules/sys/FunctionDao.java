package api.lifeplanner.models.dao.modules.sys;

import api.lifeplanner.models.dao.builder.SpecDateAxis;
import api.lifeplanner.models.entities.modules.sys.Function;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Created at: 24/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Function
 * Table: sys_functions
 * Description: DAO for {@link Function} rows in sys_functions, with optional {@link Specification} filters.
 */

@Repository
public interface FunctionDao extends JpaRepository<Function, Long>, JpaSpecificationExecutor<Function> {

    SpecDateAxis<Function> CREATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("createdAt");

    SpecDateAxis<Function> UPDATED_DATE_AXIS = SpecDateAxis.forTimestampAttribute("updatedAt");

    Optional<Function> findByCode(String code);

    boolean existsByCode(String code);

    boolean existsByCodeAndIdNot(String code, Long id);

    static Specification<Function> selectWhereId(Long id) {
        return (root, query, cb) -> cb.equal(root.get("id"), id);
    }

    static Specification<Function> selectWhereCode(String code) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("code")), "%" + code.toLowerCase() + "%");
    }

    static Specification<Function> selectWhereName(String name) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    static Specification<Function> selectWhereEntity(String entity) {
        EnumEntity enumEntity = EnumEntity.valueOf(entity.trim().toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("entity"), enumEntity);
    }

    static Specification<Function> selectWhereModule(String module) {
        EnumModules enumModule = EnumModules.valueOf(module.trim().toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("module"), enumModule);
    }

    static Specification<Function> selectWhereHttpMethod(String method) {
        EnumHttpMethod httpMethod = EnumHttpMethod.valueOf(method.trim().toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("httpMethod"), httpMethod);
    }
}
