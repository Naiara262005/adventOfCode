package software.aoc.day09;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CinemaScreen {

    private final List<Tile> polygon;

    public CinemaScreen(List<Tile> polygon) {
        this.polygon = polygon;
    }

    // --- PARTE 1: Rectángulo más grande sin restricciones ---
    public long findMaxRectangleArea() {
        return generateAllPairsStream()
                .mapToLong(Pair::area) // Transformación directa a long
                .max()                 // Operación terminal
                .orElse(0);
    }

    // --- PARTE 2: Rectángulo más grande válido (Rojo/Verde) ---
    public long findMaxValidRectangleArea() {
        return generateAllPairsStream()
                .filter(this::isValidRectangle)
                .mapToLong(Pair::area)
                .max()
                .orElse(0);
    }

    // --- LÓGICA DE VALIDACIÓN GEOMÉTRICA (Funcional) ---

    private boolean isValidRectangle(Pair pair) {
        int minX = Math.min(pair.t1.x(), pair.t2.x());
        int maxX = Math.max(pair.t1.x(), pair.t2.x());
        int minY = Math.min(pair.t1.y(), pair.t2.y());
        int maxY = Math.max(pair.t1.y(), pair.t2.y());

        // Las otras dos esquinas implícitas
        Tile c3 = new Tile(minX, maxY);
        Tile c4 = new Tile(maxX, minY);

        // REGLA: (Esquinas válidas) Y (Sin intersecciones internas)
        return Stream.of(c3, c4).allMatch(this::isPointInsideOrOnBoundary)
                && !hasInteriorIntersections(minX, maxX, minY, maxY);
    }

    // ¿El punto es válido (Rojo o Verde)?
    private boolean isPointInsideOrOnBoundary(Tile p) {
        return isOnBoundary(p) || isStrictlyInside(p);
    }

    // ¿Está sobre una línea verde/roja?
    private boolean isOnBoundary(Tile p) {
        return streamEdges().anyMatch(edge -> edge.contains(p));
    }

    // ¿Está estrictamente dentro del polígono?
    private boolean isStrictlyInside(Tile p) {
        long intersections = streamEdges()
                // Filtro 1: La arista cruza la altura Y del punto
                .filter(edge -> (edge.u.y() > p.y()) != (edge.v.y() > p.y()))
                // Filtro 2: El punto está a la izquierda de la intersección (Rayo hacia +X)
                .filter(edge -> p.x() < edge.intersectX(p.y()))
                .count();

        // Si el número de intersecciones es impar, está dentro.
        return (intersections % 2) != 0;
    }

    // ¿Algún borde del polígono cruza el interior del rectángulo?
    private boolean hasInteriorIntersections(int minX, int maxX, int minY, int maxY) {
        return streamEdges().anyMatch(edge ->
                // Caso Vertical: X dentro del rango, Y se solapan
                (edge.isVertical()
                        && edge.u.x() > minX && edge.u.x() < maxX
                        && Math.max(minY, edge.minY()) < Math.min(maxY, edge.maxY()))
                        ||
                        // Caso Horizontal: Y dentro del rango, X se solapan
                        (edge.isHorizontal()
                                && edge.u.y() > minY && edge.u.y() < maxY
                                && Math.max(minX, edge.minX()) < Math.min(maxX, edge.maxX()))
        );
    }

    // --- UTILIDADES DE STREAMS ---

    // Genera flujo de aristas del polígono
    private Stream<Edge> streamEdges() {
        int n = polygon.size();
        return IntStream.range(0, n)
                .mapToObj(i -> new Edge(polygon.get(i), polygon.get((i + 1) % n)));
    }

    // Genera todas las combinaciones de pares
    private Stream<Pair> generateAllPairsStream() {
        int n = polygon.size();
        return IntStream.range(0, n).boxed()
                .flatMap(i -> IntStream.range(i + 1, n)
                        .mapToObj(j -> new Pair(polygon.get(i), polygon.get(j))));
    }

    // --- RECORDS INTERNOS  ---
    private record Pair(Tile t1, Tile t2) {
        long area() { return t1.areaWith(t2); }
    }

    private record Edge(Tile u, Tile v) {
        boolean isVertical() { return u.x() == v.x(); }
        boolean isHorizontal() { return u.y() == v.y(); }
        int minX() { return Math.min(u.x(), v.x()); }
        int maxX() { return Math.max(u.x(), v.x()); }
        int minY() { return Math.min(u.y(), v.y()); }
        int maxY() { return Math.max(u.y(), v.y()); }

        // ¿El punto está en este segmento?
        boolean contains(Tile p) {
            return (isVertical() && u.x() == p.x() && p.isBetweenY(u.y(), v.y()))
                    || (isHorizontal() && u.y() == p.y() && p.isBetweenX(u.x(), v.x()));
        }

        double intersectX(int y) {
            return (double)(v.x() - u.x()) * (y - u.y()) / (v.y() - u.y()) + u.x();
        }
    }
}