package api.lifeplanner.models.utils.shared;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Created at: 19/03/2026
 * Author: Vitor Guimarães TI
 * Description: Utility class for password encryption and validation using BCrypt.
 */

public final class PasswordCrypto {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    private PasswordCrypto() { }

    public static String encodePassword(String password) {
        return encoder.encode(password);
    }

    public static boolean matchesPassword(String rawPassword, String hashedPassword) {
        return encoder.matches(rawPassword, hashedPassword);
    }
}
