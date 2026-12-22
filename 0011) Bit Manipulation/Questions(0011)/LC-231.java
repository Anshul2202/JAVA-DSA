// 231 - Power of Two

class Solution231 {
    public boolean isPowerOfTwo(int n) {

        if(n < 1) return false;
        
        if((n & (n - 1)) == 0) return true;
        else return false;
    }
}