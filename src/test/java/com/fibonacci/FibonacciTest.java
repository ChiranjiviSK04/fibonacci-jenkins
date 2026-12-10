package com.fibonacci;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FibonacciTest {

    @Test
    void testTenTerms() {
        assertArrayEquals(
            new int[]{0, 1, 1, 2, 3, 5, 8, 13, 21, 34},
            Fibonacci.generate(10)
        );
    }

    @Test
    void testOneTerm() {
        assertArrayEquals(new int[]{0}, Fibonacci.generate(1));
    }

    @Test
    void testTwoTerms() {
        assertArrayEquals(new int[]{0, 1}, Fibonacci.generate(2));
    }

    @Test
    void testZeroTerms() {
        assertThrows(IllegalArgumentException.class,
                     () -> Fibonacci.generate(0));
    }

    @Test
    void testNegativeTerms() {
        assertThrows(IllegalArgumentException.class,
                     () -> Fibonacci.generate(-5));
    }
}
