package software.aoc.day11;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ReactorNetwork {

    private final Map<String, Device> graph;
    private final Map<String, Long> memo; // Caché para Memoización

    public ReactorNetwork(List<Device> devices) {
        this.graph = devices.stream()
                .collect(Collectors.toMap(Device::name, Function.identity()));
        this.memo = new HashMap<>();
    }

    // --- Parte 1: Caminos simples ---
    public long countDistinctPaths(String startNode, String endNode) {
        memo.clear();
        return dfs(startNode, endNode);
    }

    // --- Parte 2: Caminos obligatorios por intermediarios ---
    public long countPathsVisitingBoth(String start, String end, String mid1, String mid2) {
        // Opción A: start -> mid1 -> mid2 -> end
        // Calculamos los segmentos por separado
        long routeA = countDistinctPaths(start, mid1)
                * countDistinctPaths(mid1, mid2)
                * countDistinctPaths(mid2, end);

        // Opción B: start -> mid2 -> mid1 -> end
        long routeB = countDistinctPaths(start, mid2)
                * countDistinctPaths(mid2, mid1)
                * countDistinctPaths(mid1, end);

        // En un DAG, normalmente solo una de estas rutas será > 0,
        // pero sumamos ambas
        return routeA + routeB;
    }

    // Algoritmo DFS (Depth First Search) con Memoización y Streams
    private long dfs(String current, String target) {
        if (current.equals(target)) return 1;
        if (memo.containsKey(current)) return memo.get(current);

        Device device = graph.get(current);
        if (device == null) return 0;

        // Suma declarativa de los caminos de los hijos
        long totalPaths = device.outputs().stream()
                .mapToLong(neighbor -> dfs(neighbor, target))
                .sum();

        memo.put(current, totalPaths);
        return totalPaths;
    }
}