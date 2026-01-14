package software.aoc.day11;

import java.util.Arrays;
import java.util.List;

public record Device(String name, List<String> outputs) {

    // Factory Method: Encapsula el parsing
    public static Device parse(String line) {
        String[] parts = line.split(":");
        String name = parts[0].trim();

        List<String> outputs = Arrays.stream(parts[1].trim().split("\\s+"))
                .map(String::trim)
                .toList();

        return new Device(name, outputs);
    }
}