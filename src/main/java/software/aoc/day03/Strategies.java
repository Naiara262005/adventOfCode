package software.aoc.day03;

import software.aoc.core.CandidateNumber;

public class Strategies {

    // Lógica Parte A: Busca el mayor par de dígitos
    public static CandidateNumber maxPair(String line) {
        long max = 0;
        char[] digits = line.toCharArray();

        // Algoritmo imperativo eficiente
        for (int i = 0; i < digits.length - 1; i++) {
            for (int j = i + 1; j < digits.length; j++) {
                int tens = Character.getNumericValue(digits[i]);
                int units = Character.getNumericValue(digits[j]);
                long value = (tens * 10L) + units;
                if (value > max) max = value;
            }
        }
        return new CandidateNumber(String.valueOf(max));
    }

    // Lógica Parte B: MaxDozen
    public static CandidateNumber maxDozen(String line) {
        if (line.length() < 12) return new CandidateNumber("0");

        StringBuilder result = new StringBuilder();
        int lastPos = -1;
        int targetLength = 12;

        for (int i = 0; i < targetLength; i++) {
            int neededAtEnd = targetLength - 1 - i;
            int searchLimit = line.length() - neededAtEnd;

            char maxDigit = '/'; // ASCII menor que '0'
            int newPos = -1;

            for (int k = lastPos + 1; k < searchLimit; k++) {
                char current = line.charAt(k);
                if (current == '9') {
                    maxDigit = '9';
                    newPos = k;
                    break;
                }
                if (current > maxDigit) {
                    maxDigit = current;
                    newPos = k;
                }
            }
            result.append(maxDigit);
            lastPos = newPos;
        }
        return new CandidateNumber(result.toString());
    }
}