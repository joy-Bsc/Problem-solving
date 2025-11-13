public class ValidAnangram {
    public static boolean isAnangram(String s , String p) {
        if(s.length()!=p.length()) return false;
        int [] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
            counts[p.charAt(i) - 'a']--;

        }
        for (int count : counts) {
            if(count != 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(isAnangram("anagram","nagaram"));
    }
}
