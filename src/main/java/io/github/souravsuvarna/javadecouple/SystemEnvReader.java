package io.github.souravsuvarna.javadecouple;

import java.util.Map;

public class SystemEnvReader {

    public Map<String, String> getEnvironmentVariables() {
        return System.getenv();
    }

    public String get(String key) {
        return System.getenv(key);
    }
}