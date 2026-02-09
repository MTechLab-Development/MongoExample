package dev.mtechteam.mongoexample.utils;

import io.github.cdimascio.dotenv.Dotenv;
import java.util.Optional;

public final class EnvUtil {
    private static final Dotenv DOTENV = Dotenv.configure().ignoreIfMissing().load();

    private EnvUtil() {}

    public static Optional<String> get(String key) {
        return Optional.ofNullable(System.getenv(key))
                .or(() -> Optional.ofNullable(System.getProperty(key)))
                .or(() -> Optional.ofNullable(DOTENV.get(key)));
    }

    public static Optional<Boolean> getBoolean(String key) {
        return get(key).map(Boolean::parseBoolean);
    }

    public static Optional<Integer> getInt(String key) {
        return get(key).flatMap(value -> {
            try {
                return Optional.of(Integer.parseInt(value));
            } catch (NumberFormatException e) {
                return Optional.empty();
            }
        });
    }

    public static Optional<Long> getLong(String key) {
        return get(key).flatMap(value -> {
            try {
                return Optional.of(Long.parseLong(value));
            } catch (NumberFormatException e) {
                return Optional.empty();
            }
        });
    }
}