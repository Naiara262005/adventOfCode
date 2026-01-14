import software.aoc.day09.*;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Day09Test {

    // --- Tile (Primitiva) ---
    @Test
    void testTile_AreaAndLogic() {
        Tile t1 = new Tile(0, 0);
        Tile t2 = new Tile(10, 5);

        // Área del rectángulo formado por esquinas opuestas: (10-0+1)*(5-0+1) = 11*6 = 66
        assertEquals(66, t1.areaWith(t2));

        // Caso Límite: Mismo punto (1x1)
        assertEquals(1, t1.areaWith(t1));
    }

    // --- CinemaScreen ---
    @Test
    void testScreen_ValidRectangle_Convex() {
        // Cuadrado simple 10x10
        List<Tile> polygon = List.of(new Tile(0,0), new Tile(10,0), new Tile(10,10), new Tile(0,10));
        CinemaScreen screen = new CinemaScreen(polygon);

        // El área válida máxima es el propio cuadrado (11*11=121)
        assertEquals(121, screen.findMaxValidRectangleArea());
    }

    @Test
    void testScreen_InvalidRectangle_Concave() {
        // Forma de 'U'. Puntos (0,0), (3,0), (3,2), (2,2), (2,1), (1,1), (1,2), (0,2)
        // Un rectángulo que cruce el hueco de la U debe ser inválido.
        List<Tile> polygon = List.of(
                new Tile(0,0), new Tile(3,0), new Tile(3,3),
                new Tile(0,3)
        );
        // Simplifiquemos para test de unidad: Polígono 'L'
        // (0,0)->(2,0)->(2,2)->(1,2)->(1,1)->(0,1)
        List<Tile> lShape = List.of(
                new Tile(0,0), new Tile(2,0), new Tile(2,2),
                new Tile(1,2), new Tile(1,1), new Tile(0,1)
        );
        CinemaScreen screen = new CinemaScreen(lShape);


        long maxArea = screen.findMaxValidRectangleArea();

        // No debe ser el bounding box completo (9)
        assertNotEquals(9, maxArea);
    }
}