// 78 - Subsets

import java.util.*;

class Solution78 {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        int size = 1 << nums.length;
        
        for(int n = 0; n < size; n++){

            List<Integer> list = new ArrayList<>();
            for(int i = 0; i < nums.length; i++){

                if((n & (1 << i)) != 0) list.add(nums[i]);
            }
            ans.add(list);
        }

        return ans;
    }
}