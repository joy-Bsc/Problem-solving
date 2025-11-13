public class StringToInteger {
    public static int stringToInt(String s){
        int n = s.length();
        int sign = 1;
        int res = 0;
        int i = 0;
        while(i< n && s.charAt(i)==' '){
            i++;
        }
        while(i< n && (s.charAt(i) == '+' || s.charAt(i) == '-')){
            sign = (s.charAt(i) == '+') ? 1 : -1;
            i++;
        }
        while(i < n && Character.isDigit(s.charAt(i))){
            int digit = s.charAt(i) - '0';
            if(res > (Integer.MAX_VALUE - digit)/10){
                return (sign == 1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;

            }
            res = res * 10 + digit;
            i++;
        }
        return sign * res;
    }
     public static void main(String[] args) {
        String s = "-042";
        System.out.println(stringToInt(s));
    }
}
