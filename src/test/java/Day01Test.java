
import org.junit.jupiter.api.Test;
import software.aoc.day01.*;

import static org.junit.jupiter.api.Assertions.*;

class Day01Test {

    // --- PRUEBAS DE LÓGICA (Dial) ---

    @Test
    void testStandardMovement() {
        // Caso Normal: Movimiento simple sin dar la vuelta
        Dial dial = new Dial(); // Empieza en 50
        dial.move(10);
        assertEquals(60, dial.getPosition());
    }

    @Test
    void testWrapAroundBoundary() {
        // Caso Límite: Llegar exactamente al límite (100 -> 0)
        Dial dial = new Dial(); // 50
        dial.move(50); // 50+50 = 100
        assertEquals(0, dial.getPosition(), "Al llegar a 100 debe volver a 0");

        // Caso Límite: Pasar del límite (101 -> 1)
        dial.move(101);
        assertEquals(1, dial.getPosition());
    }

    @Test
    void testNegativeBoundary() {
        // Caso Límite: Restar hasta dar la vuelta por abajo
        Dial dial = new Dial(); // Empieza en 0 (tras el test anterior o new)
        dial.reset(); // 50

        // 50 - 60 = -10 -> Debe ser 90
        dial.move(-60);
        assertEquals(90, dial.getPosition(), "Debe manejar negativos correctamente");
    }

    // --- PRUEBAS DE DATOS  ---

    @Test
    void testOrderParsingNormal() {
        Order o = Order.parse("R10");
        assertEquals(1, o.getSign());
        assertEquals(10, o.steps());
    }

    @Test
    void testOrderParsingEdgeCases() {
        // Caso Límite: Espacios en blanco
        Order o = Order.parse("  L5  ");
        assertEquals(-1, o.getSign());
        assertEquals(5, o.steps());
    }

    @Test
    void testOrderParsingError() {
        // Caso Robustez: Entrada vacía o basura
        assertThrows(Exception.class, () -> Order.parse(""));
        assertThrows(Exception.class, () -> Order.parse("ABC"));
    }

    @Test
    void testMultipleLoops() {
        Dial dial = new Dial(); // Pos 50
        // Límite 100. Mover -250 pasos.
        // -250 es -2 vueltas completas (-200) y -50 extra.
        // 50 - 50 = 0.
        dial.move(-250);
        assertEquals(0, dial.getPosition());
    }
}