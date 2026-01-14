package software.aoc.day07;

import java.util.List;
import java.util.stream.IntStream;

public class TachyonManifold {
    private final char[][] grid;
    private final int width;
    private final int height;

    // 1. CONSTRUCTOR PRIVADO: Restringe la creación directa
    // Solo acepta los datos ya procesados.
    private TachyonManifold(char[][] grid) {
        this.grid = grid;
        this.height = grid.length;
        this.width = (height > 0) ? grid[0].length : 0;
    }

    // 2. FACTORY METHOD: Encapsula la lógica de creación y transformación.
    public static TachyonManifold from(List<String> lines) {
        // USO DE STREAMS PARA CREAR EL ARRAY 2D
        char[][] grid = lines.stream()
                .map(String::toCharArray) // map: Convierte String a char[]
                .toArray(char[][]::new);  // collect/toArray: Agrupa en un array de arrays

        return new TachyonManifold(grid);
    }

    // USO DE STREAMS DE PRIMITIVOS
    public int findStartColumn() {
        // IntStream evita el autoboxing, mejorando el rendimiento
        return IntStream.range(0, width)
                .filter(c -> grid[0][c] == 'S')
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("S no encontrada"));
    }

    public char getCharAt(int row, int col) {
        // Diseño por Contrato: Validación de precondiciones
        if (row < 0 || row >= height || col < 0 || col >= width) {
            return ' ';
        }
        return grid[row][col];
    }

    public int getHeight() { return height; }
    public int getWidth() { return width; }
}