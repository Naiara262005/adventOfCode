package software.aoc.day05;

// Record: Inmutable.
public record SeedRange(long start, long end) implements Comparable<SeedRange> {

    // Constructor compacto para validar integridad de datos
    public SeedRange {
        if (start > end) {
            throw new IllegalArgumentException("Rango inválido: start > end");
        }
    }

    public boolean contains(long number) {
        return number >= start && number <= end;
    }

    public long length() {
        return (end - start) + 1;
    }

    // Lógica de intersección/fusión básica
    public boolean overlaps(SeedRange other) {
        return Math.max(this.start, other.start) <= Math.min(this.end, other.end);
    }

    // Implementación de Comparable para poder ordenar listas fácilmente
    @Override
    public int compareTo(SeedRange other) {
        return Long.compare(this.start, other.start);
    }
}