// 137 - Single Number II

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
}