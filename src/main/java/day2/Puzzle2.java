package day2;

import java.util.HashMap;
import java.util.Map;

public class Puzzle2 {

    public long solve(Map<Character, Map<Character, Integer>> graph, String input) {
        Map<Character, Integer> qtyMap = new HashMap<>();
        for (char ch : input.toCharArray()) {
            qtyMap.put(ch, qtyMap.getOrDefault(ch, 0) + 1);
        }

        long result = 0L;
        char cursor = 'r';
        while (!qtyMap.isEmpty()) {
            char nei = furthestNeighbour(graph.get(cursor), qtyMap);
            int distance = graph.get(cursor).get(nei);
            int qty = qtyMap.get(nei);

            qtyMap.remove(cursor);
            qtyMap.remove(nei);
            cursor = nei;
            result += distance;
            qty -= 1;
            result += 6L * qty;
        }

        return result;
    }

    private char furthestNeighbour(Map<Character, Integer> neighbours, Map<Character, Integer> qtyMap) {
        int maxDistance = 0;
        char ch = '0';
        for (Map.Entry<Character, Integer> entry : neighbours.entrySet()) {
            if (qtyMap.containsKey(entry.getKey()) && maxDistance < entry.getValue()) {
                maxDistance = entry.getValue();
                ch = entry.getKey();
            }
        }
        return ch;
    }

}
