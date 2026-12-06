
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Count frequency
        for(int i = 0; i < nums.length; i++) {
            int a = nums[i];
            map.put(a, map.getOrDefault(a, 0) + 1);
        }

        // Step 2: Store unique numbers
        List<Integer> list = new ArrayList<>(map.keySet());

        // Step 3: Sort by frequency (highest first)
        Collections.sort(list, (a, b) ->
            map.get(b) - map.get(a)
        );

        // Step 4: Store top k elements
        int[] result = new int[k];

        for(int i = 0; i < k; i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}
