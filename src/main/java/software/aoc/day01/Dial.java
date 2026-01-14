package software.aoc.day01;

public class Dial {
    private int position = 50;
    private static final int LIMIT = 100;

    // Métodos de negocio claros
    public int move(int displacement) {
        // Math.floorMod maneja los negativos correctamente (aritmética modular)
        this.position = Math.floorMod(this.position + displacement, LIMIT);
        return this.position;
    }

    public void reset() { this.position = 50; }
    public int getPosition() { return position; }
}