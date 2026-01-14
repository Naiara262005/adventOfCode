package software.aoc.day08;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record JunctionBox(long x, long y, long z) {

    private static final Pattern PATTERN = Pattern.compile("(-?\\d+),(-?\\d+),(-?\\d+)");

    // Factory Method: Encapsula la lógica de parseo
    public static JunctionBox parse(String line) {
        Matcher m = PATTERN.matcher(line);
        if (!m.matches()) throw new IllegalArgumentException("Invalid format");
        return new JunctionBox(
                Long.parseLong(m.group(1)),
                Long.parseLong(m.group(2)),
                Long.parseLong(m.group(3))
        );
    }

    public long distanceSq(JunctionBox other) {
        long dx = x - other.x;
        long dy = y - other.y;
        long dz = z - other.z;
        return dx*dx + dy*dy + dz*dz;
    }
}