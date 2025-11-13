public class Factorial2 {
    long factorial(int n) {
        if(n == 0) return 1;
        else return n * factorial(n-1);
    }
    public static void main(String[] args) {
      Factorial2 f = new Factorial2();
      System.out.println(f.factorial(13));

    }
}
