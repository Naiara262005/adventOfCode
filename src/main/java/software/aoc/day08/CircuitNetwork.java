package software.aoc.day08;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CircuitNetwork {

    private final List<JunctionBox> boxes;
    // Estado interno para el algoritmo de Union-Find (encapsulado aquí para simplificar)
    private int[] parent;
    private int[] size;
    private int setsCount;

    public CircuitNetwork(List<JunctionBox> boxes) {
        this.boxes = boxes;
    }

    // --- LÓGICA PARTE 1 ---
    public long solvePartOne(int limit) {
        initializeDSU(); // Prepara los arrays

        // Generar y procesar las 'limit' mejores conexiones
        generateConnectionsStream()
                .limit(limit)
                .forEach(conn -> union((int) conn[0], (int) conn[1]));

        // Calcular producto de los 3 circuitos más grandes
        return IntStream.range(0, parent.length)
                .filter(i -> parent[i] == i) // Solo raíces
                .mapToObj(i -> size[i])
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .mapToLong(Integer::longValue)
                .reduce(1, (a, b) -> a * b);
    }

    // --- LÓGICA PARTE 2 ---
    public long solvePartTwo() {
        initializeDSU();

        // Buscamos la conexión que unifica todo (setsCount == 1)
        long[] finalConnection = generateConnectionsStream()
                .filter(conn -> {
                    boolean merged = union((int) conn[0], (int) conn[1]);
                    return merged && setsCount == 1; // Condición de parada
                })
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No se unificó la red"));

        // Producto de coordenadas X
        long x1 = boxes.get((int) finalConnection[0]).x();
        long x2 = boxes.get((int) finalConnection[1]).x();
        return x1 * x2;
    }

    // --- MÉTODOS PRIVADOS (Encapsulamiento de la complejidad) ---

    // Genera un Stream de conexiones ordenadas por distancia: long[]{u, v, dist}
    private java.util.stream.Stream<long[]> generateConnectionsStream() {
        int n = boxes.size();
        return IntStream.range(0, n).boxed()
                .flatMap(i -> IntStream.range(i + 1, n)
                        .mapToObj(j -> {
                            long dist = boxes.get(i).distanceSq(boxes.get(j));
                            return new long[]{i, j, dist}; // Array temporal en lugar de Objeto Connection
                        }))
                .sorted(Comparator.comparingLong(arr -> arr[2])); // Ordenar por distancia
    }

    // Inicializa las estructuras de Union-Find
    private void initializeDSU() {
        int n = boxes.size();
        this.parent = IntStream.range(0, n).toArray();
        this.size = IntStream.range(0, n).map(i -> 1).toArray();
        this.setsCount = n;
    }

    // Algoritmo Find con Path Compression
    private int find(int i) {
        if (parent[i] == i) return i;
        parent[i] = find(parent[i]);
        return parent[i];
    }

    // Algoritmo Union por tamaño
    private boolean union(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) {
            if (size[rootI] < size[rootJ]) {
                parent[rootI] = rootJ;
                size[rootJ] += size[rootI];
            } else {
                parent[rootJ] = rootI;
                size[rootI] += size[rootJ];
            }
            setsCount--;
            return true;
        }
        return false;
    }
}