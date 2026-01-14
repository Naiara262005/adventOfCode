package software.aoc.day04;

import java.util.List;

public class Grid {
    private final char[][] data;
    private final int rows;
    private final int cols;

    // Constructor que clona o transforma la entrada para protegerse
    public Grid(List<String> lines) {
        this.rows = lines.size();
        this.cols = lines.get(0).length();
        this.data = new char[rows][cols];

        for (int r = 0; r < rows; r++) {
            this.data[r] = lines.get(r).toCharArray();
        }
    }

    public boolean isRollAt(int r, int c) {
        // Encapsulamiento: La validación de límites es responsabilidad del Grid
        if (r < 0 || r >= rows || c < 0 || c >= cols) return false;
        return data[r][c] == '@';
    }

    // Mutador controlado (necesario para la simulación Parte B)
    public void removeRoll(PaperRoll p) {
        if (isRollAt(p.row(), p.col())) {
            data[p.row()][p.col()] = '.';
        }
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    // Método de utilidad para contar vecinos
    public int countNeighbors(int r, int c) {
        int count = 0;
        for (int ro = -1; ro <= 1; ro++) {
            for (int co = -1; co <= 1; co++) {
                if (ro == 0 && co == 0) continue;
                if (isRollAt(r + ro, c + co)) count++;
            }
        }
        return count;
    }
}