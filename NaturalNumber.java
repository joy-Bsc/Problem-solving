
public class NaturalNumber {
   static final int N = 10;

   static void number(int n) {
       if(n<=N){
           System.out.print(n + " ");
           number(n+1);

       }
   }
    public static void main(String[] args) {
       number(1);
    }
}
