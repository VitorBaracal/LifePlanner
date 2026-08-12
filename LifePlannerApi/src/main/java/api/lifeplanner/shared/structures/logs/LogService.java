package api.lifeplanner.shared.structures.logs;

import api.lifeplanner.models.dao.modules.sys.LogDao;
import api.lifeplanner.models.entities.modules.sys.Log;
import org.springframework.stereotype.Service;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Description: Persists audit {@link Log} rows built by {@link StructureLogBuilder} for the logging interceptor.
 */

@Service
public class LogService {

    private final LogDao logDao;

    public LogService(LogDao logDao) {
        this.logDao = logDao;
    }

    public void save(Log log) {
        logDao.save(log);
    }
}
