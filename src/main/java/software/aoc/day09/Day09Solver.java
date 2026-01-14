package software.aoc.day09;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import java.util.List;

public class Day09Solver implements Solver {

    private final InputSource input;

    // Constructor Privado
    private Day09Solver(InputSource input) {
        this.input = input;
    }

    // Factory Method Estático
    public static Day09Solver create(InputSource input) {
        return new Day09Solver(input);
    }

    @Override
    public String solvePartOne() {
        // Carga y ejecución lógica para Parte 1 (Cualquier rectángulo)
        CinemaScreen screen = loadScreen();
        return String.valueOf(screen.findMaxRectangleArea());
    }

    @Override
    public String solvePartTwo() {
        // Carga y ejecución lógica para Parte 2 (Rectángulos válidos)
        CinemaScreen screen = loadScreen();
        return String.valueOf(screen.findMaxValidRectangleArea());
    }

    // Método privado auxiliar (Principio DRY)
    private CinemaScreen loadScreen() {
        List<Tile> polygon = input.readAsStream() // Stream<String>
                .map(Tile::parse)                 // Map String -> Tile
                .toList();                        // Collect
        return new CinemaScreen(polygon);
    }
}