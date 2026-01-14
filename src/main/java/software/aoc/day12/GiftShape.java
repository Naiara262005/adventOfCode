package software.aoc.day12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Record para inmutabilidad
public record GiftShape(boolean[][] grid, int width, int height) {

    // Factory Method
    public static GiftShape fromLines(List<String> lines) {
        int h = lines.size();
        int w = lines.stream().mapToInt(String::length).max().orElse(0);
        boolean[][] grid = new boolean[h][w];

        for (int r = 0; r < h; r++) {
            for (int c = 0; c < lines.get(r).length(); c++) {
                if (lines.get(r).charAt(c) == '#') {
                    grid[r][c] = true;
                }
            }
        }
        return new GiftShape(grid, w, h);
    }

    // Genera las 8 posibles variantes (rotaciones y flips) únicas
    public List<GiftShape> generateUniqueVariants() {
        Set<String> signatures = new HashSet<>(); // Para evitar duplicados (ej: rotar un cuadrado)
        List<GiftShape> variants = new ArrayList<>();

        GiftShape current = this;
        for (int i = 0; i < 2; i++) { // 0: Normal, 1: Flipped
            for (int j = 0; j < 4; j++) { // 4 Rotaciones
                String sig = current.toSignature();
                if (signatures.add(sig)) {
                    variants.add(current);
                }
                current = current.rotate();
            }
            current = current.flip();
        }
        return variants;
    }

    // --- Operaciones Geométricas Privadas ---

    private GiftShape rotate() {
        boolean[][] newGrid = new boolean[width][height];
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                if (grid[r][c]) newGrid[c][height - 1 - r] = true;
            }
        }
        return new GiftShape(newGrid, height, width); // width y height se intercambian
    }

    private GiftShape flip() {
        boolean[][] newGrid = new boolean[height][width];
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                if (grid[r][c]) newGrid[r][width - 1 - c] = true;
            }
        }
        return new GiftShape(newGrid, width, height);
    }

    // Representación única para el Set (hash visual)
    private String toSignature() {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : grid) {
            for (boolean cell : row) sb.append(cell ? '#' : '.');
            sb.append('\n');
        }
        return sb.toString();
    }

    // Calcula el área real (número de #)
    public int solidArea() {
        int area = 0;
        for (boolean[] row : grid) for (boolean cell : row) if (cell) area++;
        return area;
    }
}