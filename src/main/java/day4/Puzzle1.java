package day4;

import java.util.List;

public class Puzzle1 {

    public long solve(List<String> arr) {
        long result = 0L;
        for (String str : arr) {
            result += countInstructions(str);
        }
        return result;
    }

    private long countInstructions(String str) {
        for (int i = 1; i < str.length(); i++) {
            String substring = str.substring(0, i);
            if (isValid(str.toCharArray(), substring.toCharArray())) {
                return i;
            }
        }
        return str.length();
    }

    private boolean isValid(char[] str, char[] substring) {
        int idx = substring.length;

        while (idx < str.length) {
            for (int i = 0; i < substring.length && (i + idx) < str.length; i++) {
                if (substring[i] != str[i + idx] && substring[i] != '?' && str[i + idx] != '?') {
                    return false;
                }
                if (substring[i] == '?' && str[i + idx] != '?') {
                    substring[i] = str[i + idx];
                }
            }
            idx += substring.length;
        }

        return true;
    }

}
