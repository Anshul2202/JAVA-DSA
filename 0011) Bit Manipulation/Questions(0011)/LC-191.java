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

    public int hammingWeight2(int n) {
        
        int cnt = 0;
        while(n != 0){
            n = n & (n - 1);
            cnt++;
        }

        return cnt;
    }
}