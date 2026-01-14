package software.aoc.day02;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import java.util.regex.Pattern;
import java.util.stream.LongStream;

public class Day02Solver implements Solver {

    private final InputSource source;
    private static final Pattern SPLIT_PATTERN = Pattern.compile("[,\\s]+");

    private Day02Solver(InputSource source) { this.source = source; }

    public static Day02Solver create(InputSource source) {
        return new Day02Solver(source);
    }

    // Método privado que encapsula la lógica.
    private long sumValid(Day02Validator validator) {
        return source.readAsLines().stream()
                .flatMap(line -> SPLIT_PATTERN.splitAsStream(line))
                .flatMap(part -> {
                    if (part.contains("-")) {
                        // Expansión de rangos
                        String[] bounds = part.split("-");
                        long start = Long.parseLong(bounds[0]);
                        long end = Long.parseLong(bounds[1]);
                        return LongStream.rangeClosed(start, end).mapToObj(String::valueOf);
                    } else {
                        return java.util.stream.Stream.of(part);
                    }
                })
                .filter(validator)                      // 1. Filtramos los que cumplen la condición
                .mapToLong(Long::parseLong)             // 2. Convertimos el String a long primitivo
                .sum();                                 // 3. SUMAMOS sus valores
    }

    @Override
    public String solvePartOne() {
        return String.valueOf(sumValid(Validators::isBalanced));
    }

    @Override
    public String solvePartTwo() {
        return String.valueOf(sumValid(Validators::isRecursive));
    }
}