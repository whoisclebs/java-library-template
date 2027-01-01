package com.example.myproject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GreeterTest {
    @Test
    void greetsWithoutTheSpacesAroundTheName() {
        assertEquals("Hello, Ada!", Greeter.greet("  Ada "));
    }

    @Test
    void rejectsABlankName() {
        assertThrows(IllegalArgumentException.class, () -> Greeter.greet(" "));
    }
}
