package software.aoc.day06;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class SheetParser {

    private static final Pattern NUM_PATTERN = Pattern.compile("-?\\d+");

    // Enum simple para configurar el modo de lectura
    public enum Mode { ROWS, COLUMNS }

    public static List<MathProblem> parse(List<String> lines, Mode mode) {
        List<MathProblem> blocks = new ArrayList<>();
        if (lines.isEmpty()) return blocks;

        int width = lines.stream().mapToInt(String::length).max().orElse(0);
        int startCol = 0;

        // 1. Barrido para encontrar columnas vacías que separan bloques
        for (int col = 0; col < width; col++) {
            if (isEmptyColumn(lines, col)) {
                if (col > startCol) {
                    blocks.add(createBlock(lines, startCol, col, mode));
                }
                startCol = col + 1;
            }
        }
        // 2. Añadir el último bloque si queda pendiente
        if (startCol < width) {
            blocks.add(createBlock(lines, startCol, width, mode));
        }
        return blocks;
    }

    // --- MÉTODOS PRIVADOS DE AYUDA ---

    private static boolean isEmptyColumn(List<String> lines, int col) {
        // Stream: Devuelve true si TODAS las filas tienen un espacio en esa columna
        return lines.stream()
                .allMatch(line -> col >= line.length() || Character.isWhitespace(line.charAt(col)));
    }

    private static MathProblem createBlock(List<String> lines, int start, int end, Mode mode) {
        // A. Detectar operador: Buscamos en el texto del bloque si hay un '*' o '+'
        String blockText = lines.stream()
                .map(l -> start < l.length() ? l.substring(start, Math.min(l.length(), end)) : "")
                .collect(Collectors.joining());

        char op = blockText.contains("*") ? '*' : '+';

        // B. Extraer números según el modo elegido
        List<Long> numbers;
        if (mode == Mode.ROWS) {
            numbers = extractFromRows(lines, start, end);
        } else {
            numbers = extractFromCols(lines, start, end);
        }

        return new MathProblem(numbers, op);
    }

    // Lógica Parte 1: Leer horizontalmente
    private static List<Long> extractFromRows(List<String> lines, int start, int end) {
        List<Long> numbers = new ArrayList<>();
        for (String line : lines) {
            if (start >= line.length()) continue;
            String segment = line.substring(start, Math.min(line.length(), end));

            // Ignoramos líneas que tienen el operador, solo queremos los números
            if (segment.contains("*") || segment.contains("+")) continue;

            Matcher m = NUM_PATTERN.matcher(segment);
            while (m.find()) numbers.add(Long.parseLong(m.group()));
        }
        return numbers;
    }

    // Lógica Parte 2: Leer verticalmente (Derecha a Izquierda)
    private static List<Long> extractFromCols(List<String> lines, int start, int end) {
        List<Long> numbers = new ArrayList<>();
        for (int col = end - 1; col >= start; col--) {
            StringBuilder sb = new StringBuilder();
            for (String line : lines) {
                if (col < line.length()) {
                    char c = line.charAt(col);
                    if (Character.isDigit(c)) sb.append(c);
                    else if (c == '-' && sb.isEmpty()) sb.append(c);
                }
            }
            if (!sb.isEmpty()) {
                try { numbers.add(Long.parseLong(sb.toString())); } catch (Exception ignored) {}
            }
        }
        return numbers;
    }
}