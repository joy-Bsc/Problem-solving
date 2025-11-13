public class ReverseNum {
    int reverse(int x) {
        int ans = 0;
        while (x != 0) {
            ans = ans * 10 + x % 10;
            x = x / 10;

        }
        return ans;
    }
    public static void main(String[] args) {
        ReverseNum r = new ReverseNum();
        System.out.println(r.reverse(15));

    }
}
