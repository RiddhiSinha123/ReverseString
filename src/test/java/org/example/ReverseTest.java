package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReverseTest {

    @Test
    void reversedString() {
        Reverse c= new Reverse();
        assertEquals("avaJ", c.reversedString("Java"));
        //assertEquals("lieN", c.reversedString("Nei"));
    }
}