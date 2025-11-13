import java.util.Arrays;

public class ReverseString2 {
    public static void reverseString(char [] str) {
        int n = str.length;
        int left = 0, right = n - 1;
        while (left < right) {
            char temp = str[left];
            str[left] = str[right];
            str[right] = temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        char[] s = {'h', 'e', 'l', 'l', 'o'};
        reverseString(s);
        System.out.println("Reversed: " + Arrays.toString(s)); // Output: ["o","l","l","e","h"]

        char[] s2 = {'H', 'a', 'n', 'n', 'a', 'h'};
        reverseString(s2);
        System.out.println("Reversed: " + Arrays.toString(s2)); // Output: ["h","a","n","n","a","H"]
    }

}

