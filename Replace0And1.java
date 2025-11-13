import static java.lang.Math.pow;

public class Replace0And1 {
    int replace(int n) {


        double ans = 0;
        int i = 0;
        while(n != 0){
            if(n % 10 == 0){
                ans = ans + 1 * pow(10, i);


            }
            else{
                ans = ans +(n % 10)* Math.pow(10, i);
            }
            n = n / 10;
            i++;

        }
        return  (int) ans;

    }
    public static void main(String[] args) {

        Replace0And1 r = new Replace0And1();
        System.out.println(r.replace(102301));
    }
}
