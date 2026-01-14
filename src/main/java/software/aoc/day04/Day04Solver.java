package software.aoc.day04;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import java.util.ArrayList;
import java.util.List;

public class Day04Solver implements Solver {

    private final InputSource input;

    private Day04Solver(InputSource input) { this.input = input; }

    public static Day04Solver create(InputSource input) {
        return new Day04Solver(input);
    }

    @Override
    public String solvePartOne() {
        // 1. Crear abstracción Grid
        Grid grid = new Grid(input.readAsLines());
        long validCount = 0;

        // 2. Iterar (Podríamos usar Streams si Grid implementara Iterable,
        // pero un bucle anidado aquí es claro y eficiente para matrices)
        for (int r = 0; r < grid.getRows(); r++) {
            for (int c = 0; c < grid.getCols(); c++) {
                // Principio: "Tell, don't ask". Grid nos dice si hay rollo y sus vecinos.
                if (grid.isRollAt(r, c) && grid.countNeighbors(r, c) < 4) {
                    validCount++;
                }
            }
        }
        return String.valueOf(validCount);
    }

    @Override
    public String solvePartTwo() {
        Grid grid = new Grid(input.readAsLines());
        long totalRemoved = 0;

        while (true) {
            List<PaperRoll> toRemove = new ArrayList<>();

            // Fase 1: Identificar candidatos
            for (int r = 0; r < grid.getRows(); r++) {
                for (int c = 0; c < grid.getCols(); c++) {
                    if (grid.isRollAt(r, c) && grid.countNeighbors(r, c) < 4) {
                        toRemove.add(new PaperRoll(r, c));
                    }
                }
            }

            // Condición de parada
            if (toRemove.isEmpty()) break;

            // Fase 2: Ejecutar cambios
            totalRemoved += toRemove.size();
            toRemove.forEach(grid::removeRoll); // Method Reference
        }

        return String.valueOf(totalRemoved);
    }
}