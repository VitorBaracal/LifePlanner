package api.lifeplanner.services.business.sys.auth;

import api.lifeplanner.controllers.middlewares.security.JwtService;
import api.lifeplanner.models.dao.modules.usr.UserDao;
import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.services.core.sys.auth.post.structures.RequestPostAuth;
import api.lifeplanner.services.core.sys.auth.post.structures.ResponsePostAuth;
import api.lifeplanner.shared.enums.messages.exceptions.EnumMessageOperation;
import api.lifeplanner.shared.enums.modules.usr.EnumUserStatus;
import api.lifeplanner.shared.exceptions.types.OperationException;
import api.lifeplanner.shared.utils.shared.PasswordCrypto;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

/**
 * Created at: 12/08/2026
 * Author: Vitor Guimarães TI
 * Module: Sys
 * Description: Business service that validates credentials and issues a JWT for active users.
 */

@Service
public class ServiceAuthenticate {

    private final JwtService jwtService;
    private final UserDao userDao;

    public ServiceAuthenticate(JwtService jwtService, UserDao userDao) {
        this.jwtService = jwtService;
        this.userDao = userDao;
    }

    public ResponsePostAuth execute(RequestPostAuth request) {

        User user = userDao.findByEmailIgnoreCaseAndStatus(request.getEmail().trim(), EnumUserStatus.ACTIVE)
            .orElseThrow(() -> new OperationException(EnumMessageOperation.OEX00042));

        if (!PasswordCrypto.matchesPassword(request.getPassword(), user.getPassword())) {
            throw new OperationException(EnumMessageOperation.OEX00042);
        }

        Date issuedAt = new Date();
        String token = jwtService.generateToken(user);
        LocalDateTime expiresAt = LocalDateTime.ofInstant(
            jwtService.expiresAtFrom(issuedAt).toInstant(),
            ZoneId.systemDefault()
        );

        return new ResponsePostAuth(token, expiresAt, user);
    }
}
