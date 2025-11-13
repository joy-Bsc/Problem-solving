public class BinaryToDecimal2 {
    int Decimal(String binary) {
        int decimal = 0;
        int base = 1;

        for (int i = binary.length()-1; i >=0; i--) {
            if (binary.charAt(i) == '1') {
                decimal += base;


            }
            base = base * 2;

        }
        return decimal;
    }
    public static void main(String[] args) {
        BinaryToDecimal2 bt = new BinaryToDecimal2();
        System.out.println(bt.Decimal("1010"));
    }
}
