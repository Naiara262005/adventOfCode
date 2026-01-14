package software.aoc.day10;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

public class Day10Solver implements Solver {

    private final InputSource input;

    private Day10Solver(InputSource input) { this.input = input; }

    public static Day10Solver create(InputSource input) { return new Day10Solver(input); }

    @Override
    public String solvePartOne() {
        return String.valueOf(input.readAsStream()
                .map(String::trim).filter(s -> !s.isEmpty())
                .map(Parser::parse)
                .mapToLong(MathLib::solvePart1)
                .sum());
    }

    @Override
    public String solvePartTwo() {
        long result = input.readAsStream()
                .map(String::trim).filter(s -> !s.isEmpty())
                .map(Parser::parse)
                .mapToLong(m -> {
                    long res = MathLib.solvePart2(m);
                    // El algoritmo retorna Long.MAX_VALUE si no hay solución, filtramos esos
                    return (res == Long.MAX_VALUE) ? 0 : res;
                })
                .sum();
        return String.valueOf(result);
    }

    private static class Parser {
        private static final Pattern PATTERN = Pattern.compile("\\[([.#]+)\\]\\s*(.*)\\s*\\{([\\d,]+)\\}");

        static Machine parse(String line) {
            Matcher m = PATTERN.matcher(line);
            if (!m.find()) throw new IllegalArgumentException("Bad input: " + line);

            // P1
            String lights = m.group(1);
            long lightsMask = IntStream.range(0, lights.length())
                    .filter(i -> lights.charAt(i) == '#')
                    .mapToLong(i -> 1L << i).sum();

            String[] btnParts = m.group(2).split("\\s+");
            List<Long> btnMasks = Arrays.stream(btnParts)
                    .map(s -> s.replaceAll("[()]", ""))
                    .map(s -> Arrays.stream(s.split(",")).filter(x -> !x.isEmpty())
                            .mapToInt(Integer::parseInt).mapToLong(i -> 1L << i).sum())
                    .toList();

            // P2
            List<BigInteger> target = Arrays.stream(m.group(3).split(","))
                    .map(BigInteger::new).toList();

            int vecSize = target.size();
            List<List<BigInteger>> matrix = Arrays.stream(btnParts)
                    .map(s -> s.replaceAll("[()]", ""))
                    .map(s -> {
                        List<BigInteger> col = new ArrayList<>();
                        for(int i=0; i<vecSize; i++) col.add(BigInteger.ZERO);
                        Arrays.stream(s.split(",")).filter(x -> !x.isEmpty())
                                .mapToInt(Integer::parseInt)
                                .filter(idx -> idx < vecSize)
                                .forEach(idx -> col.set(idx, BigInteger.ONE));
                        return col;
                    }).toList();

            return new Machine(lightsMask, btnMasks, target, matrix);
        }
    }
}