package api.lifeplanner.controllers.middlewares.config;

import api.lifeplanner.models.enums.messages.exceptions.EnumMessageFailure;
import api.lifeplanner.models.exceptions.types.FailureException;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Created at: 04/06/2026
 * Author: Vitor Guimarães TI
 * Description: Loads {@code LifePlannerApi/.env} (Java properties format) and returns entries for {@link api.lifeplanner.LifePlannerApplication} {@code setDefaultProperties}. Resolves the file from {@code user.dir}, {@code LifePlannerApi/.env}, or parent directories so IDE and Maven runs find the same secrets.
 */

public final class EnvFileLoader {

    /**
     * Keys required in {@code .env} for PostgreSQL datasource and JWT configuration.
     */
    private static final List<String> REQUIRED_KEYS = List.of(
        "spring.datasource.url",
        "spring.datasource.username",
        "spring.datasource.password",
        "jwt.secret",
        "jwt.expiration-minutes"
    );

    private EnvFileLoader() { }

    /**
     * Reads {@code .env} and returns all entries as Spring default properties. Throws {@link FailureException} if the file is missing, unreadable, or required datasource keys are blank.
     */
    public static Map<String, Object> loadRequired() {
        Path envFile = findEnvFile().orElseThrow(() -> new FailureException(EnumMessageFailure.FEX00005));
        return loadFrom(envFile);
    }

    /**
     * Builds candidate paths: {@code .env} and {@code LifePlannerApi/.env} from {@code user.dir} up to six parent levels.
     */
    private static Set<Path> candidatePaths() {
        Set<Path> candidates = new LinkedHashSet<>();
        Path dir = Path.of(System.getProperty("user.dir")).toAbsolutePath().normalize();

        for (int depth = 0; depth < 6 && dir != null; depth++) {
            candidates.add(dir.resolve(".env"));
            candidates.add(dir.resolve("LifePlannerApi").resolve(".env"));
            dir = dir.getParent();
        }

        return candidates;
    }

    /**
     * Returns the first existing path among {@link #candidatePaths()}.
     */
    private static Optional<Path> findEnvFile() {
        for (Path candidate : candidatePaths()) {
            if (Files.isRegularFile(candidate)) {
                return Optional.of(candidate);
            }
        }
        return Optional.empty();
    }

    /**
     * Parses {@code envFile}, validates {@link #REQUIRED_KEYS}, and maps each entry with {@link #normalizeValue(String)}.
     */
    private static Map<String, Object> loadFrom(Path envFile) {
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(envFile)) {
            properties.load(reader);
        } catch (IOException e) {
            throw new FailureException(EnumMessageFailure.FEX00006, envFile);
        }

        for (String key : REQUIRED_KEYS) {
            if (!properties.containsKey(key) || properties.getProperty(key).isBlank()) {
                throw new FailureException(EnumMessageFailure.FEX00020, key);
            }
        }

        return properties.entrySet().stream()
            .collect(Collectors.toMap(
                entry -> entry.getKey().toString(),
                entry -> normalizeValue(entry.getValue().toString())
            ));
    }

    /**
     * Trims values and strips optional surrounding double quotes (properties files with {@code #} in passwords).
     */
    private static String normalizeValue(String value) {
        String trimmed = value.trim();
        if (trimmed.length() >= 2 && trimmed.startsWith("\"") && trimmed.endsWith("\"")) {
            return trimmed.substring(1, trimmed.length() - 1);
        }
        return trimmed;
    }
}
