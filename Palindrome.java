public class Palindrome {
    void palindrome(int n) {
        int t = n;
        int ans = 0;
        int rev = 0;
        while (t != 0) {
            ans = ans*10 + t%10;
            t /= 10;

        }

        if(ans == n){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
    public static void main(String[] args) {
        Palindrome p = new Palindrome();

        p.palindrome(101);
        p.palindrome(1011);
    }
}
