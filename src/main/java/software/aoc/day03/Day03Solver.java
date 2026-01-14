package software.aoc.day03;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import software.aoc.core.CandidateNumber;

public class Day03Solver implements Solver {
    private final InputSource input;

    private Day03Solver(InputSource input) { this.input = input; }

    public static Day03Solver create(InputSource input) {
        return new Day03Solver(input);
    }

    // Método privado genérico para reutilizar el flujo (DRY Principle)
    private String executeStrategy(LineStrategy strategy) {
        return input.readAsStream() // Stream<String>
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(strategy::process) // Aplicamos la estrategia inyectada
                .map(CandidateNumber::value) // Extraemos el valor
                .mapToLong(Long::parseLong)
                .sum() + ""; // Convertir a String
    }

    @Override
    public String solvePartOne() {
        return executeStrategy(Strategies::maxPair);
    }

    @Override
    public String solvePartTwo() {
        return executeStrategy(Strategies::maxDozen);
    }
}