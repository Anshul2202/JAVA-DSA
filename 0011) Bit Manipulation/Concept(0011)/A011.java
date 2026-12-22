public class A011 {
    
    // Convert Decimal To Binary
    public static String convertToBin(int x){

        StringBuilder sb = new StringBuilder();
        while(x != 0){
            int rem = x % 2;
            sb.append(rem);
            x = x/2;
        }
        sb.reverse();

        return sb.toString();
    }

    // Convert Binary To Decimal
    public static int convertToDec(String s){

        int res = 0, pow = 1;

        for(int i = s.length() - 1; i >= 0; i--){
            char ch = s.charAt(i);

            if(ch == '1') res += pow;
            pow = pow * 2;
        }

        return res;
    }

    public static void main(String[] arr){

        System.out.println(convertToBin(10));
        System.out.println(convertToDec("1010"));
    }
}
