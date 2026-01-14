package software.aoc.day02;

public class Validators {

    // Validar Parte A: Longitud par y mitades iguales
    public static boolean isBalanced(String candidate) {
        if (candidate.length() % 2 != 0) return false;
        int mid = candidate.length() / 2;
        return candidate.substring(0, mid).equals(candidate.substring(mid));
    }

    // Validar Parte B: Recursividad
    public static boolean isRecursive(String candidate) {
        int len = candidate.length();
        for (int i = 1; i <= len / 2; i++) {
            if (len % i == 0 && check(candidate, i, i)) return true;
        }
        return false;
    }

    private static boolean check(String s, int index, int offset) {
        if (index == s.length()) return true;
        if (s.charAt(index) != s.charAt(index - offset)) return false;
        return check(s, index + 1, offset);
    }
}