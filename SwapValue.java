public class SwapValue {
    void swap(int a, int b) {
        a = a+b;
        b = a-b;
        a = a-b;
        System.out.println("number 1 : " +a);
        System.out.println("number 2 : " +b);
    }
    public static void main(String[] args) {
         SwapValue obj = new SwapValue();
         obj.swap(1, 2);

    }
}
