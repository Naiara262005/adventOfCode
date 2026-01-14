package software.aoc;

import software.aoc.core.FileSource;
import software.aoc.core.InputSource;
import software.aoc.core.Reporter;
import software.aoc.core.Solver;
import software.aoc.day01.Day01Solver;
import software.aoc.day02.Day02Solver;
import software.aoc.day03.Day03Solver;
import software.aoc.day04.Day04Solver;
import software.aoc.day05.Day05Solver;
import software.aoc.day06.Day06Solver;
import software.aoc.day07.Day07Solver;
import software.aoc.day08.Day08Solver;
import software.aoc.day09.Day09Solver;
import software.aoc.day10.Day10Solver;
import software.aoc.day11.Day11Solver;
import software.aoc.day12.Day12Solver;

import java.util.Map;
import static java.util.Map.entry; // Importante estático para que el código quede limpio

public class Main {
    public static void main(String[] args) {
        // 1. Configuración: Usamos Map.ofEntries para soportar más de 10 elementos
        Map<Integer, SolverFactory> days = Map.ofEntries(
                entry(1, Day01Solver::create),
                entry(2, Day02Solver::create),
                entry(3, Day03Solver::create),
                entry(4, Day04Solver::create),
                entry(5, Day05Solver::create),
                entry(6, Day06Solver::create),
                entry(7, Day07Solver::create),
                entry(8, Day08Solver::create),
                entry(9, Day09Solver::create),
                entry(10, Day10Solver::create),
                entry(11, Day11Solver::create),
                entry(12, Day12Solver::create)
        );

        // 2. Selección del día a ejecutar
        int dayToRun = 12;

        if (!days.containsKey(dayToRun)) {
            System.err.println("❌ Día no implementado: " + dayToRun);
            return;
        }

        try {
            System.out.println("🎄 === ADVENT OF CODE 2025 - DAY " + dayToRun + " === 🎄");

            // 3. Inyección de Dependencias
            String filename = String.format("input%02d.txt", dayToRun);
            InputSource source = FileSource.create(filename);

            // 4. Creación del Solver (Abstract Factory)
            Solver solver = days.get(dayToRun).create(source);

            // 5. Ejecución y Reporte
            var reporter = new Reporter<String>();

            long start = System.currentTimeMillis();
            String p1 = solver.solvePartOne();
            reporter.printResult("PART 1", p1);

            String p2 = solver.solvePartTwo();
            reporter.printResult("PART 2", p2);

        } catch (Exception e) {
            System.err.println("🔥 Error fatal ejecutando el día " + dayToRun);
            e.printStackTrace();
        }
    }

    @FunctionalInterface
    interface SolverFactory {
        Solver create(InputSource source);
    }
}