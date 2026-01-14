package software.aoc.core;

import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

public class FileSource implements InputSource {
    private final String filename;

    // PATRÓN: Constructor Privado. Restringe el uso de 'new' desde fuera.
    private FileSource(String filename) {
        this.filename = filename;
    }

    // PATRÓN: Factory Method. Encapsula la creación del objeto.
    public static FileSource create(String filename) {
        return new FileSource(filename);
    }

    @Override
    public List<String> readAsLines() {
        try {
            return Files.readAllLines(getPath());
        } catch (Exception e) {
            throw new RuntimeException("Error leyendo líneas: " + filename, e);
        }
    }

    @Override
    public Stream<String> readAsStream() {
        try {
            // Streams: Files.lines es "lazy" (perezoso), eficiente en memoria.
            return Files.lines(getPath());
        } catch (Exception e) {
            throw new RuntimeException("Error en Stream: " + filename, e);
        }
    }

    private Path getPath() throws Exception {
        URL resource = getClass().getClassLoader().getResource(filename);
        if (resource == null) throw new IllegalArgumentException("File not found: " + filename);
        return Paths.get(resource.toURI());
    }
}