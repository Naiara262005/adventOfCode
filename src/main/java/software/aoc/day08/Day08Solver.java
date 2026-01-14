package software.aoc.day08;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import java.util.List;

public class Day08Solver implements Solver {

    private final InputSource input;

    // Constructor privado para evitar 'new Day08Solver()' desde fuera
    private Day08Solver(InputSource input) {
        this.input = input;
    }

    // Factory Method público
    public static Day08Solver create(InputSource input) {
        return new Day08Solver(input);
    }

    @Override
    public String solvePartOne() {
        CircuitNetwork network = new CircuitNetwork(parseBoxes());
        return String.valueOf(network.solvePartOne(1000));
    }

    @Override
    public String solvePartTwo() {
        CircuitNetwork network = new CircuitNetwork(parseBoxes());
        return String.valueOf(network.solvePartTwo());
    }

    // Método privado para reutilizar lectura (DRY)
    private List<JunctionBox> parseBoxes() {
        return input.readAsStream()
                .map(JunctionBox::parse)
                .toList();
    }
}