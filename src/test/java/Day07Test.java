import software.aoc.day07.*;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Day07Test {

    // --- TachyonManifold (Grid) ---
    @Test
    void testManifold_CreationAndStart() {
        // S..
        // ...
        List<String> lines = List.of("S..", "...");
        TachyonManifold tm = TachyonManifold.from(lines);

        assertEquals(3, tm.getWidth());
        assertEquals(2, tm.getHeight());
        assertEquals(0, tm.findStartColumn());
    }

    @Test
    void testManifold_MissingStart() {
        List<String> lines = List.of("...", "...");
        TachyonManifold tm = TachyonManifold.from(lines);

        assertThrows(IllegalStateException.class, tm::findStartColumn);
    }

    // --- BeamSimulator ---
    @Test
    void testSimulation_Split() {
        // S
        // ^ (Splitter)
        // . . (Result: Haz izquierda, Haz derecha)
        List<String> lines = List.of(" S ", " ^ ", " . ");

        TachyonManifold tm = TachyonManifold.from(lines);
        BeamSimulator sim = new BeamSimulator(tm);

        // 1 (start) -> 2 (split) -> 2 (final)
        // La suma final debe ser 2 (dos líneas temporales vivas)
        assertEquals(2, sim.countQuantumTimelines());
    }

}