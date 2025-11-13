public class SwapValue2 {
    void swap(int a, int b) {
        a = a ^b;
        b = a ^b;
        a = a ^b;

        System.out.println("Num1 : "+a);
        System.out.println("Num2 : "+b);
    }
    public static void main(String[] args) {
        SwapValue2 s = new SwapValue2();
        s.swap(3, 4);

    }
}
