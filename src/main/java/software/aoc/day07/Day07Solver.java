package software.aoc.day07;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import java.util.List;

public class Day07Solver implements Solver {

    private final InputSource input;

    // Constructor privado para restringir la instanciación directa
    private Day07Solver(InputSource input) {
        this.input = input;
    }

    // Factory Method del Solver
    public static Day07Solver create(InputSource input) {
        return new Day07Solver(input);
    }

    @Override
    public String solvePartOne() {
        List<String> lines = input.readAsLines();

        // Factory Method estático en lugar del constructor
        // Esto respeta que el constructor de TachyonManifold sea privado.
        TachyonManifold manifold = TachyonManifold.from(lines);

        BeamSimulator simulator = new BeamSimulator(manifold);
        return String.valueOf(simulator.countSplits());
    }

    @Override
    public String solvePartTwo() {
        // 1. Lectura de datos desde la abstracción InputSource
        List<String> lines = input.readAsLines();

        // 2. Creación de objetos usando el Factory Method
        TachyonManifold manifold = TachyonManifold.from(lines);

        // 3. Inyección de dependencias al simulador
        BeamSimulator simulator = new BeamSimulator(manifold);

        // 4. Ejecución de la lógica
        return String.valueOf(simulator.countQuantumTimelines());
    }
}