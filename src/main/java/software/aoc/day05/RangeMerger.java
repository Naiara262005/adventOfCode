package software.aoc.day05;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RangeMerger {

    // Método puro: Entrada -> Salida. Sin efectos secundarios.
    public static List<SeedRange> merge(List<SeedRange> ranges) {
        if (ranges.isEmpty()) return Collections.emptyList();

        // 1. Ordenar Necesario para el algoritmo de fusión lineal
        List<SeedRange> sorted = new ArrayList<>(ranges);
        Collections.sort(sorted);

        List<SeedRange> merged = new ArrayList<>();
        SeedRange current = sorted.get(0);

        // 2. Barrido lineal
        for (int i = 1; i < sorted.size(); i++) {
            SeedRange next = sorted.get(i);

            // Si se solapan o son adyacentes (end + 1 >= start)
            if (next.start() <= current.end() + 1) {
                // Fusionar: Extendemos el final del actual
                long newEnd = Math.max(current.end(), next.end());
                current = new SeedRange(current.start(), newEnd);
            } else {
                // No solapan: Guardamos el actual y avanzamos
                merged.add(current);
                current = next;
            }
        }
        merged.add(current); // Añadir el último

        return merged;
    }
}