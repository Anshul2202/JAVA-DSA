// 137 - Single Number II

import java.util.Arrays;

class Solution137 {
    public int singleNumber(int[] nums) {

        int ans = 0;
        
        for(int bitIdx = 0; bitIdx < 32; bitIdx++){

            int cnt = 0;
            for(int i = 0; i < nums.length; i++){

                if((nums[i] & (1 << bitIdx)) != 0) cnt++;
            }

            if(cnt % 3 != 0){
                ans = ans | (1 << bitIdx);
            }
        }

        return ans;
    }

    public int singleNumber2(int[] nums) {
        
        Arrays.sort(nums);

        for(int i = 1; i < nums.length; i += 3){
            if(nums[i] != nums[i - 1]) return nums[i - 1];
        }

        return nums[nums.length - 1];
    
}
}