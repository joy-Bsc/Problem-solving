public class SumOfString {
    static void sumOfString(String str) {
        int sum = 0;
        for (int i = 0; i < str.length(); i++) {
           int ele = str.charAt(i) - '0';
           if(ele<= 9){
               sum += ele;
           }

        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        sumOfString("123456");
    }
}
