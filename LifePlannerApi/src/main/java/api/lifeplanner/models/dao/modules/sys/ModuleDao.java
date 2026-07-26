package api.lifeplanner.models.dao.modules.sys;

import api.lifeplanner.models.entities.modules.sys.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Created at: 17/04/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Entity: Module
 * Table: sys_modules
 * Description: DAO for {@link Module} rows in sys_modules (JPA repository; add {@code Specification} helpers if listing with filters is required).
 */

@Repository
public interface ModuleDao extends JpaRepository<Module, Long> {

}
