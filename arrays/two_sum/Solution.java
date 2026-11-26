package arrays.two_sum;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public int[] findIndices(int[] numbers, int targetSum) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            int needed = targetSum - numbers[i];
            if (seen.containsKey(needed)) {
                return new int[] { seen.get(needed), i };
            }
            seen.put(numbers[i], i);
        }
        return new int[0];
    }
}
