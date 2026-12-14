
import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Step 1: Add all numbers
        for(int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int maxCount = 0;

        // Step 2: Check every number
        for(int num : set) {

            // Start counting only from the beginning
            if(!set.contains(num - 1)) {

                int count = 1;
                int current = num;

                // Check consecutive numbers
                while(set.contains(current + 1)) {
                    current++;
                    count++;
                }

                maxCount = Math.max(maxCount, count);
            }
        }

        return maxCount;
    }
}
