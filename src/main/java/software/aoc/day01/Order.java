package software.aoc.day01;

public record Order(char direction, int steps) {

    // Factory Method: Lógica de parseo encapsulada aquí, no en el Main.
    // SRP: Esta clase solo sabe representar una orden.
    public static Order parse(String text) {
        String clean = text.trim();
        return new Order(clean.charAt(0), Integer.parseInt(clean.substring(1)));
    }

    public int getSign() {
        return (direction == 'R') ? 1 : -1;
    }
}