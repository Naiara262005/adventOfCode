package software.aoc.day10;

import java.math.BigInteger;
import java.util.List;
import java.util.stream.IntStream;

public record Machine(
        long lightsMask,                    // Parte 1
        List<Long> buttonMasks,             // Parte 1
        List<BigInteger> joltageTarget,     // Parte 2 (Goal)
        List<List<BigInteger>> joltageMatrix // Parte 2 (Botones)
) {
    public int numButtons() { return joltageMatrix.size(); }
    public int vectorSize() { return joltageTarget.size(); }

    // --- UTILS VECTORIALES (Inmutables) ---

    // Obtiene el vector de un botón específico
    public List<BigInteger> getButtonVector(int index) {
        return joltageMatrix.get(index);
    }

    // Suma dos vectores: v1 + v2
    public static List<BigInteger> add(List<BigInteger> v1, List<BigInteger> v2) {
        return IntStream.range(0, v1.size())
                .mapToObj(i -> v1.get(i).add(v2.get(i)))
                .toList();
    }

    // Resta: v1 - v2
    public static List<BigInteger> sub(List<BigInteger> v1, List<BigInteger> v2) {
        return IntStream.range(0, v1.size())
                .mapToObj(i -> v1.get(i).subtract(v2.get(i)))
                .toList();
    }

    // División escalar: v / 2 (división entera)
    public static List<BigInteger> div2(List<BigInteger> v) {
        return v.stream()
                .map(n -> n.divide(BigInteger.TWO))
                .toList();
    }

    // Obtiene la paridad del vector (v % 2)
    // Retorna una lista de 0s y 1s. Usada como clave en el Map.
    public static List<Integer> parity(List<BigInteger> v) {
        return v.stream()
                .map(n -> n.mod(BigInteger.TWO).intValue())
                .toList();
    }

    // Verifica si un vector es todo ceros (Caso base recursión)
    public static boolean isZero(List<BigInteger> v) {
        return v.stream().allMatch(n -> n.equals(BigInteger.ZERO));
    }

    // Verifica si v1 >= v2 elemento a elemento (para asegurar no negativos)
    public static boolean isGreaterOrEqual(List<BigInteger> v1, List<BigInteger> v2) {
        return IntStream.range(0, v1.size())
                .allMatch(i -> v1.get(i).compareTo(v2.get(i)) >= 0);
    }
}