package software.aoc.day05;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day05Solver implements Solver {

    private final InputSource input;

    // Regex para rangos (ej: "3-5")
    private static final Pattern RANGE_PATTERN = Pattern.compile("(\\d+)-(\\d+)");
    // Regex para IDs sueltos (ej: "17") - Busca líneas que SOLO tengan un número
    private static final Pattern ID_PATTERN = Pattern.compile("^\\s*(\\d+)\\s*$");

    private Day05Solver(InputSource input) {
        this.input = input;
    }

    public static Day05Solver create(InputSource input) {
        return new Day05Solver(input);
    }

    // --- PARSEADORES (SRP: Cada método extrae un tipo de dato) ---

    private List<SeedRange> parseRanges() {
        List<SeedRange> ranges = new ArrayList<>();
        List<String> lines = input.readAsLines();
        for (String line : lines) {
            Matcher m = RANGE_PATTERN.matcher(line);
            while (m.find()) {
                long start = Long.parseLong(m.group(1));
                long end = Long.parseLong(m.group(2));
                ranges.add(new SeedRange(start, end));
            }
        }
        return ranges;
    }

    private List<Long> parseAvailableIds() {
        List<Long> ids = new ArrayList<>();
        List<String> lines = input.readAsLines();
        for (String line : lines) {
            // Solo parseamos si la línea coincide con un número suelto (ID)
            // Y nos aseguramos de que NO sea parte de un rango (que tendría un guion)
            Matcher m = ID_PATTERN.matcher(line);
            if (m.matches()) {
                ids.add(Long.parseLong(m.group(1)));
            }
        }
        return ids;
    }

    // --- LÓGICA DE NEGOCIO ---

    @Override
    public String solvePartOne() {
        // 1. Obtener datos
        List<SeedRange> ranges = parseRanges();
        List<Long> availableIds = parseAvailableIds();

        // 2. Filtrar
        long freshCount = availableIds.stream()
                .filter(id -> isFresh(id, ranges)) // Predicado extraído
                .count();

        return String.valueOf(freshCount);
    }

    @Override
    public String solvePartTwo() {
        List<SeedRange> rawRanges = parseRanges();
        List<SeedRange> cleanRanges = RangeMerger.merge(rawRanges);

        long totalLength = cleanRanges.stream()
                .mapToLong(SeedRange::length)
                .sum();

        return String.valueOf(totalLength);
    }

    // Método auxiliar para claridad (Clean Code)
    private boolean isFresh(long id, List<SeedRange> ranges) {
        return ranges.stream().anyMatch(range -> range.contains(id));
    }
}