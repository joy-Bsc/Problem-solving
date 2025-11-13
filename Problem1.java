public class Problem1 {
    void LargestOfThree(int a, int b, int c) {
        if(a>b && a>c){
            System.out.println(a);
        }
        else if(b>a && b>c){
            System.out.println(b);
        }
        else{
            System.out.println(c);
        }
    }
    public static void main(String[] args) {
         Problem1 problem1 = new Problem1();
         problem1.LargestOfThree(4,5,6);

    }
}
