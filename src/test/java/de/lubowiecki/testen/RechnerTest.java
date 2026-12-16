package de.lubowiecki.testen;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class RechnerTest {

    @BeforeAll // Wird einmalig vor allen Tests ausgeführt
    public static void setupAll() {
        System.out.println("STATIC SETUP_ALL");
    }

    @BeforeEach // Wird vor jedem Tests ausgeführt
    public void setup() {
        System.out.println("SETUP");
    }

    @Test
    @DisplayName("Addition von 5 und 7")
    void plus_5_7() {
        double a = 5.0;
        double b = 7.0;
        double expected = 12.0;
        double result = Rechner.plus(a, b);
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Addition von 3 und 18")
    void plus_3_18() {
        double a = 3.0;
        double b = 18.0;
        double expected = 21.0;
        double result = Rechner.plus(a, b);
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Subtraktion von 3 und 18")
    void minus_3_18() {
        double a = 3.0;
        double b = 18.0;
        double expected = -15.0;
        double result = Rechner.minus(a, b);
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @DisplayName("Verschiedene Varianten der Addition")
    @ValueSource(doubles = {10.2, 7.18, -2.5, 33.18, -17.02})
    void plus(double b) {
        double a = 5.0;
        double expected = a + b;
        double result = Rechner.plus(a, b);
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Division durch 0")
    void div0() {
        double a = 15.0;
        double b = 0.0;
        assertThrows(ArithmeticException.class, () -> {
            Rechner.div(a, b);
        });
    }

    @RepeatedTest(100)
    @DisplayName("Zufallszahl zwischen 1 und 100 (inkl)")
    void rand() {
        int rand = Rechner.rand();
        assertTrue(rand > 0);
        assertTrue(rand <= 100);
    }


    @AfterEach // Wird nach jedem Tests ausgeführt
    public void tearDown() {
        System.out.println("TEAR_DOWN");
    }

    @AfterAll // Wird einmalig nach allen Tests ausgeführt
    public static void tearDownAll() {
        System.out.println("STATIC TEAR_DOWN_ALL");
    }
}