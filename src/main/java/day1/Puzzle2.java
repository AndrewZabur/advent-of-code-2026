package day1;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Puzzle2 {

    public Long solve(List<Integer> list) {
        Map<Integer, Integer> qtyMap = new HashMap<>();
        for (Integer num : list) {
            qtyMap.put(num, qtyMap.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        for (Map.Entry<Integer, Integer> entry : qtyMap.entrySet()) {
            pq.offer(new int[] {entry.getKey(), entry.getValue()});
        }

        long result = 1L;
        for (int i = 0; i < 3; i++) {
            result *= pq.poll()[0] * 1L;
        }

        return result;
    }
}
