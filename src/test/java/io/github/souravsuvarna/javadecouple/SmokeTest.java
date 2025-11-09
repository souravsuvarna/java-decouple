package io.github.souravsuvarna.javadecouple;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Simple smoke test to verify basic functionality
 */
class SmokeTest {

    @Test
    void testLibraryLoadsWithoutErrors() {
        assertDoesNotThrow(() -> {
            String value = Decouple.config("ANY_KEY", "default_value");
            assertEquals("default_value", value);
        });
    }

    @Test
    void testDefaultValuesWork() {
        assertEquals("default", Decouple.config("NON_EXISTENT_STRING", "default"));
        assertEquals(42, Decouple.config("NON_EXISTENT_INT", 42));
        assertTrue(Decouple.config("NON_EXISTENT_BOOL", true));
        assertEquals(3.14, Decouple.config("NON_EXISTENT_DOUBLE", 3.14));
    }

    @Test
    void testConfigWithoutDefaultReturnsNull() {
        assertNull(Decouple.config("NON_EXISTENT_KEY_WITHOUT_DEFAULT"));
    }
}