package software.aoc.day09;

public record Tile(int x, int y) {

    public static Tile parse(String line) {
        String[] parts = line.trim().split(",");
        return new Tile(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    }

    public long areaWith(Tile other) {
        return (Math.abs(this.x - other.x) + 1L) * (Math.abs(this.y - other.y) + 1L);
    }

    // Lógica Booleana Pura (Sin 'if')
    public boolean isBetweenY(int y1, int y2) {
        return this.y >= Math.min(y1, y2) && this.y <= Math.max(y1, y2);
    }

    public boolean isBetweenX(int x1, int x2) {
        return this.x >= Math.min(x1, x2) && this.x <= Math.max(x1, x2);
    }
}