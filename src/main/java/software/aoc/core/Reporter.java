package software.aoc.core;

import java.util.List;

// Generics <T>: Permite reutilizar la clase para Numbers, Strings, etc.
public class Reporter<T> {

    public void printResult(String part, String result) {
        System.out.println("[" + part + "] Resultado: " + result);
    }

    public void showListStats(List<T> items) {
        System.out.println("--- Estadísticas ---");
        System.out.println("Total elementos: " + items.size());
    }
}