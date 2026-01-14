package software.aoc.day12;

import java.util.List;

public class PackingEngine {

    private final boolean[][] board;
    private final int rows;
    private final int cols;

    public PackingEngine(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.board = new boolean[rows][cols];
    }

    // Método público que inicia la recursión
    public boolean canFit(List<GiftShape> piecesToPlace) {
        // Si el área total de piezas > área del tablero, falla
        int totalArea = piecesToPlace.stream().mapToInt(GiftShape::solidArea).sum();
        if (totalArea > rows * cols) return false;

        // Expandimos las piezas a sus variantes para uso rápido
        List<List<GiftShape>> allVariants = piecesToPlace.stream()
                .map(GiftShape::generateUniqueVariants)
                .toList();

        return solve(0, allVariants);
    }

    // Backtracking Recursivo
    private boolean solve(int pieceIndex, List<List<GiftShape>> allPiecesVariants) {
        // Caso Base: Todas las piezas colocadas
        if (pieceIndex == allPiecesVariants.size()) {
            return true;
        }

        List<GiftShape> variants = allPiecesVariants.get(pieceIndex);

        // Intentar colocar la pieza actual en todas las posiciones posibles
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                // Probamos cada variante (rotación/flip)
                for (GiftShape variant : variants) {
                    if (isValidPlacement(variant, r, c)) {
                        place(variant, r, c, true); // Marcar

                        if (solve(pieceIndex + 1, allPiecesVariants)) {
                            return true; // Éxito encontrado
                        }

                        place(variant, r, c, false); // Backtrack (Desmarcar)
                    }
                }
            }
        }
        return false;
    }

    private boolean isValidPlacement(GiftShape shape, int r, int c) {
        // Verificar límites
        if (r + shape.height() > rows || c + shape.width() > cols) return false;

        // Verificar colisiones
        for (int i = 0; i < shape.height(); i++) {
            for (int j = 0; j < shape.width(); j++) {
                if (shape.grid()[i][j] && board[r + i][c + j]) {
                    return false; // Choque
                }
            }
        }
        return true;
    }

    private void place(GiftShape shape, int r, int c, boolean state) {
        for (int i = 0; i < shape.height(); i++) {
            for (int j = 0; j < shape.width(); j++) {
                if (shape.grid()[i][j]) {
                    board[r + i][c + j] = state;
                }
            }
        }
    }
}