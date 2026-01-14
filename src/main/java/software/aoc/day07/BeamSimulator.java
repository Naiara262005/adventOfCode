package software.aoc.day07;

import java.util.AbstractMap; // Para crear entradas de mapa de forma compatible
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class BeamSimulator {

    private final TachyonManifold manifold;

    public BeamSimulator(TachyonManifold manifold) {
        this.manifold = manifold;
    }

    // --- LÓGICA PURAMENTE FUNCIONAL (Streams) ---
    public long countQuantumTimelines() {
        // Estado inicial: Mapa inmutable con la posición de entrada
        Map<Integer, Long> initialState = Map.of(manifold.findStartColumn(), 1L);

        // Usamos reduce para "acumular" el estado del universo fila a fila.
        // IntStream.range genera los índices de las filas (0..height).
        Map<Integer, Long> finalState = IntStream.range(0, manifold.getHeight())
                .boxed() // Convertimos int a Integer para usar reduce con objetos
                .reduce(initialState,                // Identidad (Estado inicial)
                        this::advanceUniverse,       // Acumulador (Función de transición)
                        (stateA, stateB) -> stateA); // Combinador (No usado en secuencial)

        // Operación terminal para sumar todas las líneas temporales vivas.
        return finalState.values().stream()
                .mapToLong(Long::longValue)
                .sum();
    }

    // Función pura que calcula el siguiente estado del universo (SRP: Lógica de transición)
    private Map<Integer, Long> advanceUniverse(Map<Integer, Long> currentState, int row) {
        return currentState.entrySet().stream()
                // 1. Filtrar haces que ya se salieron del mapa
                .filter(entry -> !isOutOfBounds(entry.getKey()))

                // 2. Expandir estados (FlatMap reemplaza la lógica de bifurcación)
                // Convierte 1 entrada en N entradas nuevas
                .flatMap(entry -> propagateParticle(entry, row))

                // 3. Reagrupar y sumar
                // Si dos partículas caen en la misma columna, Long::sum las fusiona.
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        Long::sum
                ));
    }

    // Función auxiliar para determinar la propagación
    private Stream<Map.Entry<Integer, Long>> propagateParticle(Map.Entry<Integer, Long> entry, int row) {
        int col = entry.getKey();
        long count = entry.getValue();
        char type = manifold.getCharAt(row, col);

        // Mapeo directo: Caracter -> Flujo de desplazamientos
        // Esto elimina la necesidad de estructuras de control complejas
        return getDisplacements(type)
                .map(offset -> new AbstractMap.SimpleEntry<>(col + offset, count));
    }

    // Pequeña factoría de desplazamientos (abstracción del movimiento)
    private Stream<Integer> getDisplacements(char type) {
        // Usamos operador ternario (expresión)
        // para mantener el estilo funcional.
        return (type == '^')
                ? Stream.of(-1, 1) // División: Izquierda y Derecha
                : Stream.of(0);    // Flujo normal: Centro
    }

    private boolean isOutOfBounds(int col) {
        return col < 0 || col >= manifold.getWidth();
    }

    // Parte 1
    public long countSplits() {
        // Estado inicial: Mapa con la columna de inicio y 1 haz
        Map<Integer, Long> currentBeams = Map.of(manifold.findStartColumn(), 1L);
        long totalHits = 0;

        for (int row = 0; row < manifold.getHeight(); row++) {

            // 1. Lógica de Streams: Filtramos qué haces de la fila actual tocan un '^'
            // Usamos keySet() porque en la parte 1 solo nos importa SI hay un haz, no cuántos
            final int currentRow = row;
            long hitsInRow = currentBeams.keySet().stream()
                    .filter(col -> manifold.getCharAt(currentRow, col) == '^')
                    .count();

            totalHits += hitsInRow;

            // 2. Avanzamos el universo
            // Esto cumple el principio DRY (Don't Repeat Yourself)
            currentBeams = advanceUniverse(currentBeams, row);

            // Si no quedan haces, paramos para ahorrar procesamiento
            if (currentBeams.isEmpty()) break;
        }

        return totalHits;
    }

}