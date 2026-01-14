package software.aoc.day06;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import java.util.List;

public class Day06Solver implements Solver {

    private final InputSource input;

    private Day06Solver(InputSource input) {
        this.input = input;
    }

    public static Day06Solver create(InputSource input) {
        return new Day06Solver(input);
    }

    @Override
    public String solvePartOne() {
        // Leemos todo el fichero
        List<String> lines = input.readAsLines();

        // Delegamos al Parser en modo ROWS
        List<MathProblem> blocks = SheetParser.parse(lines, SheetParser.Mode.ROWS);

        // Sumamos los resultados de cada bloque
        long total = blocks.stream().mapToLong(MathProblem::compute).sum();

        return String.valueOf(total);
    }

    @Override
    public String solvePartTwo() {
        List<String> lines = input.readAsLines();

        // Delegamos al Parser en modo COLUMNS
        List<MathProblem> blocks = SheetParser.parse(lines, SheetParser.Mode.COLUMNS);

        long total = blocks.stream().mapToLong(MathProblem::compute).sum();

        return String.valueOf(total);
    }
}