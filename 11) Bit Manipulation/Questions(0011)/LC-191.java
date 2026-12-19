// 191 - Number of 1 Bits

class Solution191 {
    public int hammingWeight(int n) {

        String binr = Integer.toBinaryString(n);
        int cnt = 0;

        for(int i = 0; i < binr.length(); i++){
            if(binr.charAt(i) == '1') cnt++;
        }

        return cnt;
    }
}