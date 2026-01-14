package software.aoc.day06;

import java.util.List;

public record MathProblem(List<Long> numbers, char operator) {

    // Lógica de negocio: El bloque sabe calcularse a sí mismo (Alta Cohesión).
    public long compute() {
        if (numbers.isEmpty()) return 0;

        return switch (operator) {
            case '+' -> numbers.stream().mapToLong(Long::longValue).sum();
            // reduce(1, ...) empieza en 1 y multiplica acumulativamente
            case '*' -> numbers.stream().mapToLong(Long::longValue).reduce(1, (a, b) -> a * b);
            default  -> 0;
        };
    }
}