package day2;

import java.util.Map;

public class Puzzle1 {


    public long solve(Map<Character, Map<Character, Integer>> graph, String input) {
        StringBuilder sb = new StringBuilder();
        sb.append('r');
        sb.append(input);

        input = sb.toString();

        long result = 0L;
        for (int i = 1; i < input.length(); i++) {
            Map<Character, Integer> neighbours = graph.get(input.charAt(i - 1));
            result += neighbours.get(input.charAt(i));
        }
        return result;
    }

}
