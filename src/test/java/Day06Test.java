import software.aoc.day06.*;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Day06Test {

    // --- MathProblem (Lógica de Cálculo) ---
    @Test
    void testCompute_Operations() {
        // Suma: 10 + 5 + (-2) = 13
        MathProblem pSum = new MathProblem(List.of(10L, 5L, -2L), '+');
        assertEquals(13, pSum.compute());

        // Multiplicación: 2 * 3 * 4 = 24
        MathProblem pMult = new MathProblem(List.of(2L, 3L, 4L), '*');
        assertEquals(24, pMult.compute());
    }

    @Test
    void testCompute_EdgeCases() {
        // Lista vacía -> 0
        assertEquals(0, new MathProblem(List.of(), '+').compute());

        // Operador desconocido -> 0
        assertEquals(0, new MathProblem(List.of(1L, 2L), '?').compute());
    }

    // --- SheetParser (Lógica de Parseo) ---
    @Test
    void testParser_BlockSeparation() {
        List<String> lines = List.of(
                "11   22",
                "+     * "
        );

        // Modo ROWS
        List<MathProblem> blocks = SheetParser.parse(lines, SheetParser.Mode.ROWS);

        assertEquals(2, blocks.size(), "Debe detectar 2 bloques separados por columnas vacías");
        assertEquals('+', blocks.get(0).operator());
        assertEquals('*', blocks.get(1).operator());

        // Validar números del primer bloque: "11" -> [11]
        // Nota: Al juntar "1 1" en "11", ahora se parsea como el número once.
        assertEquals(List.of(11L), blocks.get(0).numbers());
    }

    @Test
    void testParser_VerticalReading() {
        List<String> lines = List.of(
                "1",
                "2",
                "+"
        );

        List<MathProblem> blocks = SheetParser.parse(lines, SheetParser.Mode.COLUMNS);
        assertEquals(1, blocks.size(), "Debe ser un único bloque si no hay columnas vacías en medio");

        // Verifica que se formó el número 12 verticalmente
        // Columna 0 tiene '1' y '2' -> "12" -> 12L
        assertEquals(List.of(12L), blocks.get(0).numbers());
    }
    @Test
    void testParser_RaggedLines() {
        // Caso Límite: Líneas de diferente longitud.
        // El parser calcula el ancho máximo. Si una línea es corta,
        // no debe dar IndexOutOfBoundsException al buscar en columnas lejanas.
        List<String> lines = List.of(
                "1",        // Longitud 1
                "2 3",      // Longitud 3
                "+ *"       // Operadores
        );
        // Columna 0: 1, 2, + -> Bloque 1
        // Columna 1: ' ' (Sep)
        // Columna 2: vacío, 3, * -> Bloque 2

        List<MathProblem> blocks = SheetParser.parse(lines, SheetParser.Mode.ROWS);
        assertEquals(2, blocks.size());
        assertEquals(List.of(3L), blocks.get(1).numbers());
    }

    @Test
    void testParser_NegativeNumbers() {
        // El regex soporta negativos, pero no se probó en el parser.
        List<String> lines = List.of("-5", "-2", "+");
        MathProblem block = SheetParser.parse(lines, SheetParser.Mode.ROWS).get(0);

        assertEquals(List.of(-5L, -2L), block.numbers());
        assertEquals(-7L, block.compute());
    }
}