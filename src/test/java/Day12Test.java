import software.aoc.day12.*;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Day12Test {

    // --- GiftShape (Variantes) ---
    @Test
    void testVariants_Generation() {
        // Cuadrado 2x2: Simétrico, solo 1 variante.
        GiftShape square = GiftShape.fromLines(List.of("##", "##"));
        assertEquals(1, square.generateUniqueVariants().size());

        // Pieza L: Asimétrica, múltiples variantes (rotaciones/flips).
        GiftShape lShape = GiftShape.fromLines(List.of("##", ".#"));
        assertTrue(lShape.generateUniqueVariants().size() > 1);
    }

    // --- PackingEngine (Backtracking) ---
    @Test
    void testPacking_OptimizationAndBounds() {
        // 1. Optimización de área: Piezas suman 5, tablero 4 -> Falso inmediato.
        PackingEngine engine = new PackingEngine(2, 2);
        GiftShape p1 = GiftShape.fromLines(List.of("###"));
        GiftShape p2 = GiftShape.fromLines(List.of("##"));
        assertFalse(engine.canFit(List.of(p1, p2)));

        // 2. Caso Vacío: Siempre cabe.
        assertTrue(engine.canFit(List.of()));
    }

    @Test
    void testPacking_ComplexBacktracking() {
        // ESCENARIO DE BACKTRACKING REAL

        PackingEngine engine = new PackingEngine(2, 2);
        GiftShape lShape = GiftShape.fromLines(List.of("##", "#."));
        GiftShape dot = GiftShape.fromLines(List.of("#"));

        assertTrue(engine.canFit(List.of(lShape, dot)), "Debe encontrar la combinación correcta rotando piezas");

        // Caso imposible: Dos L en un 2x2 (Área 6 > 4, pero incluso si cupieran por area, chocan)
        assertFalse(engine.canFit(List.of(lShape, lShape)));
    }
}