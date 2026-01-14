package software.aoc.day11;

import software.aoc.core.InputSource;
import software.aoc.core.Solver;
import java.util.List;

public class Day11Solver implements Solver {

    private final InputSource input;

    // Constructor Privado
    private Day11Solver(InputSource input) {
        this.input = input;
    }

    // Factory Method
    public static Day11Solver create(InputSource input) {
        return new Day11Solver(input);
    }

    @Override
    public String solvePartOne() {
        List<Device> devices = parseDevices();
        ReactorNetwork network = new ReactorNetwork(devices);

        // Parte 1: Caminos directos you -> out
        return String.valueOf(network.countDistinctPaths("you", "out"));
    }

    @Override
    public String solvePartTwo() {
        List<Device> devices = parseDevices();
        ReactorNetwork network = new ReactorNetwork(devices);

        // Parte 2: Caminos svr -> out pasando por dac y fft
        // Usamos la lógica de composición de caminos implementada en la red
        long result = network.countPathsVisitingBoth("svr", "out", "dac", "fft");

        return String.valueOf(result);
    }

    // Método privado para evitar duplicidad de código (DRY)
    private List<Device> parseDevices() {
        return input.readAsStream()
                .map(Device::parse)
                .toList();
    }
}