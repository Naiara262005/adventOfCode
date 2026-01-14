import software.aoc.day10.*;

import org.junit.jupiter.api.Test;
import java.math.BigInteger;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Day10Test {

    // --- MathLib (Lógica Vectorial) ---
    @Test
    void testVectorMath() {
        var v1 = List.of(BigInteger.valueOf(10));
        var v2 = List.of(BigInteger.valueOf(3));

        // División entera / 2
        assertEquals(BigInteger.valueOf(5), Machine.div2(v1).get(0));

        // Resta
        assertEquals(BigInteger.valueOf(7), Machine.sub(v1, v2).get(0));

        // Paridad (10 es par -> 0)
        assertEquals(0, Machine.parity(v1).get(0));
        // Paridad (3 es impar -> 1)
        assertEquals(1, Machine.parity(v2).get(0));
    }

    @Test
    void testSolvePart1_BitwiseLogic() {
        // Objetivo: 3 (Binario 11). Botones: 1 (01) y 2 (10).
        // 1 XOR 2 = 3. Solución: pulsar ambos (2 botones).
        Machine m = new Machine(3L, List.of(1L, 2L), List.of(), List.of());
        assertEquals(2, MathLib.solvePart1(m));
    }

    @Test
    void testSolvePart2_RecursiveLogic() {
        // Caso simple: Target=2. Botón=1.

        List<BigInteger> target = List.of(BigInteger.TWO);
        List<List<BigInteger>> buttons = List.of(List.of(BigInteger.ONE));

        Machine m = new Machine(0, List.of(), target, buttons);
        assertEquals(2, MathLib.solvePart2(m));
    }

    @Test
    void testSolvePart2_NoSolution() {
        // Target=1. Botón=2. Imposible llegar a impar sumando pares.
        List<BigInteger> target = List.of(BigInteger.ONE);
        List<List<BigInteger>> buttons = List.of(List.of(BigInteger.TWO));

        Machine m = new Machine(0, List.of(), target, buttons);

        // Debe devolver MAX_VALUE (o filtrarse en el Solver)
        assertEquals(Long.MAX_VALUE, MathLib.solvePart2(m));
    }
}