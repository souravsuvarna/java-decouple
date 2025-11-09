package io.github.souravsuvarna.javadecouple;

public class TypeCaster {

    @SuppressWarnings("unchecked")
    public static <T> T cast(String value, T defaultValue) {
        if (value == null) {
            return defaultValue;
        }

        if (defaultValue instanceof Integer) {
            return (T) Integer.valueOf(parseInt(value));
        } else if (defaultValue instanceof Boolean) {
            return (T) Boolean.valueOf(parseBoolean(value));
        } else if (defaultValue instanceof Double) {
            return (T) Double.valueOf(parseDouble(value));
        } else if (defaultValue instanceof Float) {
            return (T) Float.valueOf(parseFloat(value));
        } else if (defaultValue instanceof Long) {
            return (T) Long.valueOf(parseLong(value));
        } else {
            // Default to String
            return (T) value;
        }
    }

    private static int parseInt(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static boolean parseBoolean(String value) {
        String normalized = value.trim().toLowerCase();
        return normalized.equals("true") || normalized.equals("1") || normalized.equals("yes") || normalized.equals("on");
    }

    private static double parseDouble(String value) {
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private static float parseFloat(String value) {
        try {
            return Float.parseFloat(value.trim());
        } catch (NumberFormatException e) {
            return 0.0f;
        }
    }

    private static long parseLong(String value) {
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
}