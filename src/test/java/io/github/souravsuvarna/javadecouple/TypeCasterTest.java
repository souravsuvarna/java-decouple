package io.github.souravsuvarna.javadecouple;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test the core type casting functionality
 */
class TypeCasterTest {

    @Test
    void testStringCasting() {
        assertEquals("hello", TypeCaster.cast("hello", "default"));
    }

    @Test
    void testIntegerCasting() {
        assertEquals(123, TypeCaster.cast("123", 0));
        assertEquals(0, TypeCaster.cast("invalid", 0)); // Default for invalid
    }

    @Test
    void testBooleanCasting() {
        // True variations
        assertTrue(TypeCaster.cast("true", false));
        assertTrue(TypeCaster.cast("1", false));
        assertTrue(TypeCaster.cast("yes", false));
        assertTrue(TypeCaster.cast("on", false));

        // False variations
        assertFalse(TypeCaster.cast("false", true));
        assertFalse(TypeCaster.cast("0", true));
        assertFalse(TypeCaster.cast("no", true));
        assertFalse(TypeCaster.cast("off", true));
    }

    @Test
    void testDoubleCasting() {
        assertEquals(3.14, TypeCaster.cast("3.14", 0.0), 0.001);
        assertEquals(0.0, TypeCaster.cast("invalid", 0.0), 0.001);
    }

    @Test
    void testNullHandling() {
        assertEquals("default", TypeCaster.cast(null, "default"));
        assertEquals(42, TypeCaster.cast(null, 42));
    }
}