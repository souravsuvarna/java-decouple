package io.github.souravsuvarna.javadecouple;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EnvFileLoader {
    private static final String DEFAULT_ENV_FILE = ".env";
    private static final Pattern ENV_PATTERN = Pattern.compile("^\\s*([\\w.]+)\\s*=\\s*(.*)?\\s*$");
    private static final Pattern QUOTED_PATTERN = Pattern.compile("^(['\"])(.*)\\1$");

    private final Map<String, String> envMap;
    private boolean loaded = false;

    public EnvFileLoader() {
        this.envMap = new HashMap<>();
    }

    public Map<String, String> load() {
        if (!loaded) {
            File envFile = new File(DEFAULT_ENV_FILE);
            if (envFile.exists() && envFile.isFile()) {
                parseFile(envFile);
            }
            loaded = true;
        }
        return new HashMap<>(envMap);
    }

    public Map<String, String> load(String filePath) {
        File envFile = new File(filePath);
        if (envFile.exists() && envFile.isFile()) {
            parseFile(envFile);
        }
        loaded = true;
        return new HashMap<>(envMap);
    }

    private void parseFile(File envFile) {
        try (BufferedReader reader = new BufferedReader(new FileReader(envFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                parseLine(line);
            }
        } catch (IOException e) {
            // Silent fail - if .env doesn't exist,  use system env only
        }
    }

    private void parseLine(String line) {
        // Skip empty lines and comments
        if (line == null || line.trim().isEmpty() || line.trim().startsWith("#")) {
            return;
        }

        Matcher matcher = ENV_PATTERN.matcher(line);
        if (matcher.matches()) {
            String key = matcher.group(1);
            String value = matcher.group(2);

            if (value != null) {
                // Handle quoted values
                value = value.trim();
                Matcher quotedMatcher = QUOTED_PATTERN.matcher(value);
                if (quotedMatcher.matches()) {
                    value = quotedMatcher.group(2);
                }

                // Remove inline comments
                int commentIndex = value.indexOf(" #");
                if (commentIndex != -1) {
                    value = value.substring(0, commentIndex).trim();
                }

                envMap.put(key, value);
            } else {
                envMap.put(key, "");
            }
        }
    }
}