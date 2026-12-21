// 260 - Single Number III

import java.util.*;

class Solution260 {
    public int[] singleNumber(int[] nums) {
        
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] ans = new int[2];

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int i = 0;
        for(int key : map.keySet()){
            if(map.get(key) == 1) ans[i++] = key;
        }

        return ans;
    }
}