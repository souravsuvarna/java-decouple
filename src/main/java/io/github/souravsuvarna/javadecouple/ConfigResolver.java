package io.github.souravsuvarna.javadecouple;

import java.util.Map;

public class ConfigResolver {
    private static ConfigResolver instance;
    private final EnvFileLoader envFileLoader;
    private final SystemEnvReader systemEnvReader;
    private Map<String, String> envFileMap;
    private boolean initialized = false;

    private ConfigResolver() {
        this.envFileLoader = new EnvFileLoader();
        this.systemEnvReader = new SystemEnvReader();
    }

    public static synchronized ConfigResolver getInstance() {
        if (instance == null) {
            instance = new ConfigResolver();
        }
        return instance;
    }

    private void initialize() {
        if (!initialized) {
            envFileMap = envFileLoader.load();
            initialized = true;
        }
    }

    public String get(String key) {
        return get(key, null);
    }

    public String get(String key, String defaultValue) {
        initialize();

        // Check .env file first
        if (envFileMap.containsKey(key)) {
            return envFileMap.get(key);
        }

        // Then check system environment
        String systemValue = systemEnvReader.get(key);
        if (systemValue != null) {
            return systemValue;
        }

        // Finally return default value
        return defaultValue;
    }
}