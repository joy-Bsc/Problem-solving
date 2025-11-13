public class StrStr {
    public static int strStr(String haystack  , String needle ){
        int haystackLength = haystack.length();
        int needleLength = needle.length();

        if(needleLength == 0){
            return  0;
        }
        for (int i = 0; i <=haystackLength-needleLength ; i++) {
             if(haystack.substring(i ,i+needleLength).equals(needle)){
                 return i;
             }
        }
        return -1;
    }
     public static void main(String[] args) {
        String haystack = "a";
        String needle = "a";
        System.out.println(strStr(haystack , needle));
    }
}
