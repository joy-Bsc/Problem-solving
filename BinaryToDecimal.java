public  class BinaryToDecimal {
    int binaryToDecimal(int num) {
        int ans = 0;
        int b = 1;
        while (num > 0) {
            ans = ans  + (num % 10) * b;
            num /= 10;
            b = b*2;

        }
        return ans;
    }
    public static void main(String[] args) {
          BinaryToDecimal binaryToDecimal = new BinaryToDecimal();
          System.out.println(binaryToDecimal.binaryToDecimal(11011));
    }
}
