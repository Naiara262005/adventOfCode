import software.aoc.day03.*;

import org.junit.jupiter.api.Test;
import software.aoc.core.CandidateNumber;
import static org.junit.jupiter.api.Assertions.*;

class Day03Test {

    // --- Estrategia MaxPair ---

    @Test
    void testMaxPair_Logic() {
        // Normal: "125" -> Pares: 12, 15, 25. Max = 25.
        assertEquals("25", Strategies.maxPair("125").value());
    }

    @Test
    void testMaxPair_NotEnoughDigits() {
        // Límite: Solo 1 dígito, no se puede formar par
        assertEquals("0", Strategies.maxPair("5").value());
    }

    // --- Estrategia MaxDozen ---

    @Test
    void testMaxDozen_Boundaries() {
        // Límite: Menos de 12 caracteres
        assertEquals("0", Strategies.maxDozen("12345678901").value());

        // Límite: Exactamente 12 caracteres (devuelve la misma cadena)
        String exact = "123456789012";
        assertEquals(exact, Strategies.maxDozen(exact).value());
    }

    @Test
    void testMaxDozen_GreedySearch() {
        // Lógica Compleja: El algoritmo debe saltar para encontrar el dígito mayor ('9')
        // Input: "11 9 12345678901"
        String input = "1191234567890123";

        String result = Strategies.maxDozen(input).value();
        assertTrue(result.startsWith("9"), "Debe ser 'greedy' y priorizar el 9 inicial");
        assertEquals(12, result.length());
    }
}