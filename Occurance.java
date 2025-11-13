public class Occurance {
    public static int strStr(String a, String b) {
        int n = a.length();
        int m = b.length();
        if (n == 0 || m == 0) return 0;
        for (int i = 0; i < n-m; i++) {
            if(a.substring(i,i+m).equals(b)){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println(strStr("sadbutsad","sad"));
    }
}
