// 260 - Single Number III

class Solution260 {
    public int[] singleNumber(int[] nums) {
        
        int n = 0;
        for(int i = 0; i < nums.length; i++){
            n = n ^ nums[i];
        }

        n = (n & (n - 1)) ^ n;
        int b1 = 0, b2 = 0;

        for(int i = 0; i < nums.length; i++){

            if((nums[i] & n) != 0) b1 = b1 ^ nums[i];
            else b2 = b2 ^ nums[i];
        }

        return new int[]{b1, b2};
    }
}