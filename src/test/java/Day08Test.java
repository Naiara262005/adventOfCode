import software.aoc.day08.*;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Day08Test {

    // --- JunctionBox  ---
    @Test
    void testBox_ParsingAndDistance() {
        JunctionBox b1 = JunctionBox.parse("0,0,0");
        JunctionBox b2 = JunctionBox.parse("3,4,0"); // Triángulo 3-4-5

        // Distancia euclídea al cuadrado: 3^2 + 4^2 + 0 = 9 + 16 = 25
        assertEquals(25, b1.distanceSq(b2));
    }

    @Test
    void testBox_InvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> JunctionBox.parse("invalid"));
    }

    // --- CircuitNetwork (Lógica de Red) ---
    @Test
    void testNetwork_Part1_ClusterLogic() {
        // 3 Cajas. A(0,0,0), B(1,0,0), C(100,0,0)

        JunctionBox a = new JunctionBox(0,0,0);
        JunctionBox b = new JunctionBox(1,0,0);
        JunctionBox c = new JunctionBox(100,0,0);

        CircuitNetwork net = new CircuitNetwork(List.of(a, b, c));
        assertEquals(2, net.solvePartOne(1));
    }

    @Test
    void testNetwork_Part2_Unification() {
        // Dos componentes separadas que necesitan unirse.

        JunctionBox a = new JunctionBox(0,0,0);
        JunctionBox b = new JunctionBox(10,0,0);

        CircuitNetwork net = new CircuitNetwork(List.of(a, b));
        assertEquals(0, net.solvePartTwo());

        // Caso con producto no cero
        JunctionBox c = new JunctionBox(2,0,0);
        JunctionBox d = new JunctionBox(4,0,0);
        CircuitNetwork net2 = new CircuitNetwork(List.of(c, d));
        // x1*x2 = 2*4 = 8
        assertEquals(8, net2.solvePartTwo());
    }
    @Test
    void testNetwork_Part2_ImpossibleUnification() {
        // Caso Límite: Solo 1 nodo.
        // La lógica busca reducir setsCount a 1. Si ya es 1, el stream podría estar vacío.
        JunctionBox a = new JunctionBox(0,0,0);
        CircuitNetwork net = new CircuitNetwork(List.of(a));

        assertThrows(IllegalStateException.class, net::solvePartTwo);
    }

    @Test
    void testNetwork_Part1_LimitHigherThanConnections() {
        // Caso Robustez: Pedir 1000 conexiones cuando solo hay 1 posible.
        JunctionBox a = new JunctionBox(0,0,0);
        JunctionBox b = new JunctionBox(10,0,0);
        CircuitNetwork net = new CircuitNetwork(List.of(a, b));

        // No debe lanzar excepción, solo procesar las disponibles.
        assertDoesNotThrow(() -> net.solvePartOne(1000));
    }
}