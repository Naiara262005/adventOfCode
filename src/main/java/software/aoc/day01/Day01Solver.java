package software.aoc.day01;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import java.util.List;
import java.util.stream.IntStream;

public class Day01Solver implements Solver {

    private final List<Order> orders;

    // Constructor privado (Inyección de datos procesados)
    private Day01Solver(List<Order> orders) {
        this.orders = orders;
    }

    // Factory Method: Transforma el input crudo en objetos de dominio
    public static Day01Solver create(InputSource source) {
        List<Order> parsed = source.readAsLines().stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Order::parse) // Method reference
                .toList();
        return new Day01Solver(parsed);
    }

    @Override
    public String solvePartOne() {
        Dial dial = new Dial();
        // Programación imperativa simple para la parte A
        long zeros = 0;
        for (Order order : orders) {
            dial.move(order.getSign() * order.steps());
            if (dial.getPosition() == 0) zeros++;
        }
        return String.valueOf(zeros);
    }

    @Override
    public String solvePartTwo() {
        Dial dial = new Dial();
        // STREAMS DE PRIMITIVOS:
        // flatMapToInt desglosa "R3" en "1, 1, 1" para simular paso a paso.
        // Es más eficiente en memoria (Stack) que crear objetos Integer (Heap).
        long zeros = orders.stream()
                .flatMapToInt(o -> IntStream.range(0, o.steps()).map(i -> o.getSign()))
                .map(dial::move)       // Efecto secundario controlado en el objeto Dial
                .filter(pos -> pos == 0)
                .count();
        return String.valueOf(zeros);
    }
}