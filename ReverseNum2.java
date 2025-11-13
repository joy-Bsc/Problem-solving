public class ReverseNum2 {
    int reverse(int x, int ans) {

        if( x == 0){
            return ans;
        }
        ans = ans * 10 + x % 10;

        return reverse(x/10 ,ans);

    }
    public static void main(String[] args) {
        ReverseNum2 obj = new ReverseNum2();
        System.out.println(obj.reverse(12 ,0));

    }
}
