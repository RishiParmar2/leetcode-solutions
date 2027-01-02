import java.util.Collections;

class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap();

        for(int i = 0; i < nums.length; i++) {
            if(!map.containsKey(nums[i])){
                map.put(nums[i], 1);
            } else {
                map.put(nums[i], map.get(nums[i]) + 1);
            }
        }

        if(map.isEmpty()) return 0;

        int maxCount = 0;
        Set<Integer> keys = map.keySet();

        for(int num: keys) {
            if(!map.containsKey(num - 1)) {
                int current = num;
                int count = 1;

                while(map.containsKey(current + 1)) {
                    current++;
                    count++;
                }
                maxCount = Math.max(count, maxCount);
            }
        }

        return maxCount;
    }
}