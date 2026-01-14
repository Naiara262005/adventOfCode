package software.aoc.core;

/**
 * Representa un número o cadena candidata a ser validada.
 * Se mueve al Core para ser reutilizada por Day02, Day03, etc.
 */
public record CandidateNumber(String value) {

    // Constructor compacto para validaciones (opcional)
    public CandidateNumber {
        if (value == null) {
            throw new IllegalArgumentException("El valor del candidato no puede ser null");
        }
    }

    /**
     * Devuelve el valor como long primitivo.
     * Útil para operaciones matemáticas (Día 1, Día 5).
     */
    public long asLong() {
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            throw new IllegalStateException("El candidato no es un número válido: " + value, e);
        }
    }

    /**
     * value.length().
     * Útil para el Día 2 (validar longitud par).
     */
    public int length() {
        return value.length();
    }

    /**
     * value.substring().
     * Permite operar sobre el candidato sin exponer el String interno directamente.
     */
    public String substring(int start, int end) {
        return value.substring(start, end);
    }

    /**
     * value.charAt().
     * Útil para lógica de recursividad o comprobación de dígitos.
     */
    public char charAt(int index) {
        return value.charAt(index);
    }

    @Override
    public String toString() {
        return value;
    }
}