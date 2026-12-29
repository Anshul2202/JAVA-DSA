// 45 - Jump Game II

class Solution45 {
    public int jump(int[] nums) {
        
        int jumps = 0, l = 0, r = 0;
        while(r < nums.length - 1){
            
            int max = 0;
            for(int i = l; i <= r; i++){
                max = Math.max(max, nums[i] + i);
            }
            l = r + 1;
            r = max;
            jumps++;
        }

        return jumps;
    }
}