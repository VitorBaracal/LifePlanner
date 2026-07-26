package api.lifeplanner.controllers.middlewares.security;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.models.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.models.exceptions.types.FailureException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Description: Issues and validates HS256 JWTs using {@code jwt.secret} and {@code jwt.expiration-minutes} from the environment. Claims: {@code id}, {@code username}, {@code exp}.
 */

@Service
public class JwtService {

    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String BEARER_PREFIX = "Bearer ";

    private static final String CLAIM_ID = "id";
    private static final String CLAIM_USERNAME = "username";

    private final SecretKey secretKey;
    private final long expirationMillis;

    public JwtService(
        @Value("${jwt.secret}") String secret,
        @Value("${jwt.expiration-minutes}") long expirationMinutes
    ) {
        if (secret == null || secret.isBlank()) {
            throw new FailureException(EnumMessageFailure.FEX00020, "jwt.secret");
        }
        if (expirationMinutes <= 0) {
            throw new FailureException(EnumMessageFailure.FEX00020, "jwt.expiration-minutes");
        }
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
        this.expirationMillis = expirationMinutes * 60_000L;
    }

    /**
     * Builds a signed JWT for the given active user (used by the auth web service).
     */
    public String generateToken(User user) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expirationMillis);

        return Jwts.builder()
            .claim(CLAIM_ID, user.getId())
            .claim(CLAIM_USERNAME, user.getUsername())
            .issuedAt(now)
            .expiration(expiry)
            .signWith(secretKey)
            .compact();
    }

    /**
     * Returns token expiry instant for the configured TTL from {@code issuedAt}.
     */
    public Date expiresAtFrom(Date issuedAt) {
        return new Date(issuedAt.getTime() + expirationMillis);
    }

    /**
     * Extracts the JWT from {@code Authorization: Bearer <token>}.
     */
    public String extractBearerToken(String authorizationHeader) {
        if (authorizationHeader == null || authorizationHeader.isBlank()) {
            throw new FailureException(EnumMessageFailure.FEX00008);
        }
        if (!authorizationHeader.regionMatches(true, 0, BEARER_PREFIX, 0, BEARER_PREFIX.length())) {
            throw new FailureException(EnumMessageFailure.FEX00007);
        }
        String token = authorizationHeader.substring(BEARER_PREFIX.length()).trim();
        if (token.isEmpty()) {
            throw new FailureException(EnumMessageFailure.FEX00008);
        }
        return token;
    }

    /**
     * Verifies signature and expiration, then returns the user id from the token payload.
     */
    public Long parseAndValidate(String rawJwt) {
        try {
            Claims claims = Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(rawJwt)
                .getPayload();

            Number idClaim = claims.get(CLAIM_ID, Number.class);

            if (idClaim == null) {
                throw new FailureException(EnumMessageFailure.FEX00009);
            }

            return idClaim.longValue();
        } catch (ExpiredJwtException e) {
            throw new FailureException(EnumMessageFailure.FEX00009);
        } catch (JwtException | IllegalArgumentException e) {
            throw new FailureException(EnumMessageFailure.FEX00009);
        }
    }
}
