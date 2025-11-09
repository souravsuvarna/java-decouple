package io.github.souravsuvarna.javadecouple;

/**
 * Java Decouple - A simple configuration library for loading environment variables and .env files
 *
 * <p>Usage:
 * <pre>
 * {@code
 * String host = Decouple.config("DB_HOST", "localhost");
 * int port = Decouple.config("DB_PORT", 3306);
 * boolean debug = Decouple.config("DEBUG", false);
 * }
 * </pre>
 *
 * <p>Fallback order: .env file → system environment → default value
 */
public class Decouple {
    private static final ConfigResolver configResolver = ConfigResolver.getInstance();

    private Decouple() {
        // Utility class - prevent instantiation
    }

    /**
     * Get configuration value without default (returns null if not found)
     *
     * @param key the configuration key to look up
     * @return the configuration value or null if not found
     */
    public static String config(String key) {
        return configResolver.get(key);
    }

    /**
     * Get configuration value with default
     *
     * @param key the configuration key to look up
     * @param defaultValue the default value to return if key is not found
     * @return the configuration value or defaultValue if not found
     */
    public static String config(String key, String defaultValue) {
        return configResolver.get(key, defaultValue);
    }

    /**
     * Get typed configuration value with default.
     * Type is automatically inferred from the default value.
     *
     * @param key the configuration key to look up
     * @param defaultValue the default value (also determines return type)
     * @return the configuration value cast to the type of defaultValue
     */
    @SuppressWarnings("unchecked")
    public static <T> T config(String key, T defaultValue) {
        String value = configResolver.get(key);

        if (value == null && defaultValue == null) {
            return null;
        }

        if (value == null) {
            return defaultValue;
        }

        return TypeCaster.cast(value, defaultValue);
    }
}
