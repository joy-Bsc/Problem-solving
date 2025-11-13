public class GCD {
    int gcd(int a, int b) {
        int result =( a<b ? a : b);
        while(result>0){
            if(a % result == 0 && b % result == 0){
                break;
            }
            result--;
        }
        return result;
    }
    public static void main(String[] args) {
        GCD gcd = new GCD();
        System.out.println(gcd.gcd(98,56));

    }
}
