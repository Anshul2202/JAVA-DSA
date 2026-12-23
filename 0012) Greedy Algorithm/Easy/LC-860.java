// 860 - Lemonade Change

class Solution860 {
    public boolean lemonadeChange(int[] bills) {
        
        int fiveD = 0, tenD = 0;
        for(int i = 0; i < bills.length; i++){

            if(bills[i] == 5) fiveD++;
            else if(bills[i] == 10){
                tenD++;
                fiveD--;
            }
            else{
                if(tenD >= 1){
                    tenD--;
                    fiveD--;
                }
                else{
                    fiveD -= 3;
                }
            }

            if(fiveD < 0) return false;
        }

        return true;
    }
}