class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int maxCount = 0;
        int majority = 0;

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for(int val : map.keySet()){

            if(map.get(val) > maxCount){

                maxCount = map.get(val);
                majority = val;

            }
        }

        return majority;
    }
}