package software.aoc.day03;

import software.aoc.core.CandidateNumber;

// PATRÓN: Strategy / Command
// Define una familia de algoritmos, encapsula cada uno, y los hace intercambiables.
@FunctionalInterface
public interface LineStrategy {
    CandidateNumber process(String line);
}