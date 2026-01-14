import software.aoc.day02.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Day02Test {

    // --- PARTE A: isBalanced (Mitades exactas) ---

    @Test
    void testIsBalanced_HappyPath() {
        // Caso Normal: Dos mitades iguales
        assertTrue(Validators.isBalanced("123123"));
    }

    @Test
    void testIsBalanced_Boundaries() {
        // Caso Límite: Longitud Impar (imposible dividir)
        assertFalse(Validators.isBalanced("121"), "Longitud impar debe ser falso");

        // Caso Límite: Cadena vacía (0 es par, mitades iguales)
        assertTrue(Validators.isBalanced(""), "Cadena vacía debería ser válida");
    }

    @Test
    void testIsBalanced_Negative() {
        // Caso: Longitud par pero contenido distinto
        assertFalse(Validators.isBalanced("123456"));
    }

    // --- PARTE B: isRecursive (Patrón repetido) ---

    @Test
    void testIsRecursive_HappyPath() {
        // Caso Normal: Patrón repetido 3 veces
        assertTrue(Validators.isRecursive("121212"));
    }

    @Test
    void testIsRecursive_Boundaries() {
        // Caso Límite: Patrón de 1 carácter ("1") repetido
        assertTrue(Validators.isRecursive("11111"));

        // Caso Límite: Patrón es la mitad exacta (equivale a Parte A)
        assertTrue(Validators.isRecursive("123123"));
    }

    @Test
    void testIsRecursive_BrokenPattern() {
        // Caso: Casi recursivo pero falla al final
        assertFalse(Validators.isRecursive("121213"));
    }
}