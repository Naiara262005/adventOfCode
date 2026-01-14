import software.aoc.day11.*;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Day11Test {

    // --- Parsing ---
    @Test
    void testDeviceParse() {
        Device d = Device.parse("node: a b c");
        assertEquals("node", d.name());
        assertEquals(3, d.outputs().size());
        assertTrue(d.outputs().contains("b"));
    }

    // --- ReactorNetwork (DFS) ---
    @Test
    void testPaths_DiamondStructure() {
        // Estructura clásica de rombo: 2 caminos posibles
        // start -> A -> end
        // start -> B -> end
        List<Device> devices = List.of(
                new Device("start", List.of("A", "B")),
                new Device("A", List.of("end")),
                new Device("B", List.of("end")),
                new Device("end", List.of())
        );
        ReactorNetwork net = new ReactorNetwork(devices);
        assertEquals(2, net.countDistinctPaths("start", "end"));
    }

    @Test
    void testPaths_DeadEndAndNonExistent() {
        // Caso Mezclado
        List<Device> devices = List.of(
                new Device("start", List.of("ghost", "deadEnd", "end")),
                new Device("deadEnd", List.of()),
                new Device("end", List.of())
        );
        ReactorNetwork net = new ReactorNetwork(devices);

        assertEquals(1, net.countDistinctPaths("start", "end"));
    }

    @Test
    void testPart2_MustVisitBoth() {
        // start -> mid1 -> mid2 -> end (Único camino válido que visita ambos)
        List<Device> devices = List.of(
                new Device("start", List.of("mid1")),
                new Device("mid1", List.of("mid2")),
                new Device("mid2", List.of("end")),
                new Device("end", List.of())
        );
        ReactorNetwork net = new ReactorNetwork(devices);

        assertEquals(1, net.countPathsVisitingBoth("start", "end", "mid1", "mid2"));
    }
}