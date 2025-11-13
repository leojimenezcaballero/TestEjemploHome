package com.testarea;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {
    @Test
    void testSuma() {
        int resultado = 2 + 3;
        // 2 + 3 == 5 — update assertion to match the computed result
        assertEquals(5, resultado);
    }
}
