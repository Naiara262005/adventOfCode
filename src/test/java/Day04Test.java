import software.aoc.day04.*;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Day04Test {

    @Test
    void testGrid_StandardCount() {
        // Grid 2x2
        // @ .
        // . @
        Grid grid = new Grid(List.of("@.", ".@"));

        // (0,0) tiene vecino en (1,1) -> Total 1
        assertEquals(1, grid.countNeighbors(0, 0));
    }

    @Test
    void testGrid_OutOfBoundsSafety() {
        // Caso Robustez: Acceder fuera de la matriz no debe lanzar Excepción
        Grid grid = new Grid(List.of("@"));

        assertFalse(grid.isRollAt(-1, 0), "Fila negativa");
        assertFalse(grid.isRollAt(0, 50), "Columna excesiva");

        // Contar vecinos en coordenadas inválidas devuelve 0, no error
        assertEquals(0, grid.countNeighbors(-5, -5));
    }

    @Test
    void testGrid_FullSaturation() {
        // Caso Límite: Celda rodeada por todos lados (8 vecinos)
        List<String> input = List.of(
                "@@@",
                "@@@",
                "@@@"
        );
        Grid grid = new Grid(input);

        // El centro (1,1) debe tener 8 vecinos
        assertEquals(8, grid.countNeighbors(1, 1));
    }
    @Test
    void testGrid_Mutation() {
        // Configuración inicial: Un rollo en (0,0)
        Grid grid = new Grid(List.of("@"));
        assertTrue(grid.isRollAt(0, 0));

        // Ejecutar cambio
        grid.removeRoll(new PaperRoll(0, 0));

        // Verificar estado post-cambio
        assertFalse(grid.isRollAt(0, 0), "El rollo debería haberse eliminado (convertido en '.')");
    }
}