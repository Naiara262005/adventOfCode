package software.aoc.day12;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class Day12Solver implements Solver {

    private final InputSource input;

    private Day12Solver(InputSource input) {
        this.input = input;
    }

    public static Day12Solver create(InputSource input) {
        return new Day12Solver(input);
    }

    @Override
    public String solvePartOne() {
        List<String> lines = input.readAsLines();

        // 1. Separar Shapes y Regions
        List<GiftShape> shapes = new ArrayList<>();
        List<String> regionLines = new ArrayList<>();

        parseInput(lines, shapes, regionLines);

        // 2. Procesar cada región con Streams
        long fittingRegions = regionLines.stream()
                .filter(line -> processRegion(line, shapes))
                .count();

        return String.valueOf(fittingRegions);
    }

    @Override
    public String solvePartTwo() {
        return "TODO: ¡Los elfos están demasiado ocupados empaquetando!";
    }

    // --- Lógica de Coordinación ---

    private boolean processRegion(String line, List<GiftShape> catalog) {
        try {
            // Parsear línea "12x5: 1 0 1 0 3 2"
            String[] parts = line.split(":");
            String[] dims = parts[0].trim().split("x");
            int w = Integer.parseInt(dims[0]);
            int h = Integer.parseInt(dims[1]);

            String[] counts = parts[1].trim().split("\\s+");

            // Crear la lista plana de piezas requeridas
            List<GiftShape> requiredPieces = new ArrayList<>();
            for (int i = 0; i < counts.length; i++) {
                int count = Integer.parseInt(counts[i]);
                if (count > 0) {
                    GiftShape shape = catalog.get(i);
                    IntStream.range(0, count).forEach(n -> requiredPieces.add(shape));
                }
            }

            // Ejecutar motor
            PackingEngine engine = new PackingEngine(h, w);
            return engine.canFit(requiredPieces);

        } catch (Exception e) {
            System.err.println("Error procesando región: " + line);
            throw e;
        }
    }

    private void parseInput(List<String> lines, List<GiftShape> shapes, List<String> regionLines) {
        List<String> buffer = new ArrayList<>();
        boolean readingShapes = true;

        for (String line : lines) {
            if (line.trim().isEmpty()) continue;

            // DETECCIÓN DE CAMBIO DE SECCIÓN (Shapes -> Regions)
            // Una línea de región empieza con dígito y tiene una 'x' (ej: "4x4: ...")
            // Y no termina en ':' (porque las formas empiezan con "0:")
            boolean isRegionLine = Character.isDigit(line.charAt(0)) && line.contains("x") && !line.trim().endsWith(":");

            if (readingShapes && isRegionLine) {
                readingShapes = false;
                // CRUCIAL: Guardar la última forma que estaba en el buffer antes de cambiar de modo
                if (!buffer.isEmpty()) {
                    shapes.add(GiftShape.fromLines(buffer));
                    buffer.clear();
                }
            }

            if (readingShapes) {
                if (line.trim().endsWith(":")) { // Nuevo índice "0:"
                    if (!buffer.isEmpty()) {
                        shapes.add(GiftShape.fromLines(buffer));
                        buffer.clear();
                    }
                    // No añadimos la línea "0:" al buffer, solo marca separación
                } else {
                    buffer.add(line);
                }
            } else {
                regionLines.add(line);
            }
        }

        // Añadir la última forma pendiente si el archivo terminara sin regiones
        if (!buffer.isEmpty() && readingShapes) {
            shapes.add(GiftShape.fromLines(buffer));
        }
    }
}