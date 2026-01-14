package software.aoc.day10;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class MathLib {

    // --- PARTE 1: FUERZA BRUTA  ---
    public static long solvePart1(Machine m) {
        long limit = 1L << m.buttonMasks().size();
        return LongStream.range(0, limit).parallel()
                .filter(mask -> {
                    long res = IntStream.range(0, m.buttonMasks().size())
                            .filter(i -> ((mask >> i) & 1) == 1)
                            .mapToLong(i -> m.buttonMasks().get(i))
                            .reduce(0, (a, b) -> a ^ b);
                    return res == m.lightsMask();
                })
                .map(Long::bitCount).min().orElse(0);
    }

    // --- PARTE 2: ALGORITMO RECURSIVO DE DESCOMPOSICIÓN  ---

    // Estructura auxiliar para guardar (Patrón Vectorial, Coste)
    private record Pattern(List<BigInteger> vector, int cost) {}

    public static long solvePart2(Machine m) {
        // 1. Pre-calcular patrones (Agrupados por paridad)
        Map<List<Integer>, List<Pattern>> patternsByParity = precomputePatterns(m);

        // 2. Resolver recursivamente con Memoización
        Map<List<BigInteger>, Long> memo = new HashMap<>();

        return solveRecursive(m.joltageTarget(), patternsByParity, memo);
    }

    // Genera las combinaciones de botones y las agrupa por su paridad [0, 1, 0...]
    private static Map<List<Integer>, List<Pattern>> precomputePatterns(Machine m) {
        Map<List<Integer>, List<Pattern>> out = new HashMap<>();
        int limit = 1 << m.numButtons();

        // Stream
        IntStream.range(0, limit).forEach(mask -> {
            // Calcular suma de botones para esta máscara
            List<BigInteger> sumVector = IntStream.range(0, m.numButtons())
                    .filter(i -> ((mask >> i) & 1) == 1)
                    .mapToObj(m::getButtonVector)
                    .reduce(zeros(m.vectorSize()), Machine::add);

            int cost = Integer.bitCount(mask);
            List<Integer> parity = Machine.parity(sumVector);

            // Guardar en el mapa (Si ya existe uno con esa paridad y mismo vector, nos quedamos el menor coste)
            out.computeIfAbsent(parity, k -> new java.util.ArrayList<>()).add(new Pattern(sumVector, cost));
        });
        return out;
    }

    // Lógica recursiva: min(cost + 2 * solve((goal - pattern)/2))
    private static long solveRecursive(List<BigInteger> goal,
                                       Map<List<Integer>, List<Pattern>> patterns,
                                       Map<List<BigInteger>, Long> memo) {

        // Caso Base: Goal es 0 -> Coste 0
        if (Machine.isZero(goal)) return 0;

        // Memoización
        if (memo.containsKey(goal)) return memo.get(goal);

        List<Integer> currentParity = Machine.parity(goal);
        List<Pattern> candidates = patterns.getOrDefault(currentParity, List.of());

        // Buscar el mínimo entre los candidatos compatibles
        long minCost = candidates.stream()
                .filter(p -> Machine.isGreaterOrEqual(goal, p.vector))
                .mapToLong(p -> {
                    List<BigInteger> nextGoal = Machine.div2(Machine.sub(goal, p.vector));

                    long remainingCost = solveRecursive(nextGoal, patterns, memo);

                    // Si el camino recursivo devolvió infinito/error (usamos -1 o MAX_VALUE), propagar
                    if (remainingCost == Long.MAX_VALUE) return Long.MAX_VALUE;

                    return p.cost + 2 * remainingCost;
                })
                .min()
                .orElse(Long.MAX_VALUE); // Valor centinela para "sin solución"

        memo.put(goal, minCost);
        return minCost;
    }

    // Helper para vector de ceros
    private static List<BigInteger> zeros(int size) {
        return IntStream.range(0, size).mapToObj(i -> BigInteger.ZERO).toList();
    }
}