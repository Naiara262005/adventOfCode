import software.aoc.day05.*;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Day05Test {

    // --- SeedRange  ---

    @Test
    void testSeedRange_Validation() {
        // Límite: Start > End debe lanzar excepción (Constructor compacto)
        assertThrows(IllegalArgumentException.class, () -> new SeedRange(10, 5));

        // Límite: Start == End (Longitud 1)
        SeedRange point = new SeedRange(5, 5);
        assertEquals(1, point.length());
        assertTrue(point.contains(5));
    }

    // --- RangeMerger  ---

    @Test
    void testMerge_Overlapping() {
        // Caso Normal: Solapamiento parcial
        // [1-5] y [4-8] -> Deben fusionarse en [1-8]
        List<SeedRange> ranges = List.of(
                new SeedRange(1, 5),
                new SeedRange(4, 8)
        );
        List<SeedRange> merged = RangeMerger.merge(ranges);

        assertEquals(1, merged.size());
        assertEquals(new SeedRange(1, 8), merged.get(0));
    }

    @Test
    void testMerge_Adjacent() {
        // Caso Límite: Adyacentes (se tocan)
        // [1-5] y [6-10] -> Deben fusionarse en [1-10] porque 5+1=6
        List<SeedRange> ranges = List.of(
                new SeedRange(1, 5),
                new SeedRange(6, 10)
        );
        List<SeedRange> merged = RangeMerger.merge(ranges);

        assertEquals(1, merged.size());
        assertEquals(new SeedRange(1, 10), merged.get(0));
    }

    @Test
    void testMerge_UnsortedInput() {
        // Caso Robustez: Lista desordenada
        // [10-20], [1-5] -> RangeMerger debe ordenarlos internamente
        List<SeedRange> ranges = List.of(
                new SeedRange(10, 20),
                new SeedRange(1, 5)
        );
        List<SeedRange> merged = RangeMerger.merge(ranges);

        // El primero debe ser [1-5]
        assertEquals(1, merged.get(0).start());
    }

    @Test
    void testMerge_Gap() {
        // Caso: Rangos separados por un hueco grande
        // [1-5] y [10-15] -> NO deben fusionarse
        List<SeedRange> ranges = List.of(
                new SeedRange(1, 5),
                new SeedRange(10, 15)
        );
        List<SeedRange> merged = RangeMerger.merge(ranges);

        assertEquals(2, merged.size(), "Debe mantener dos rangos separados");
        assertEquals(new SeedRange(1, 5), merged.get(0));
        assertEquals(new SeedRange(10, 15), merged.get(1));
    }
}