public class SearchElement {
    static int searchIndex(int [] arr , int target) {
        int n = arr.length;
        for(int i=0;i<n;i++) {
            if(arr[i] == target) {
                return i;
            }

        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println(searchIndex(new int [] {1,2,3,4,5,6,7,8,9}, 9));
    }
}
