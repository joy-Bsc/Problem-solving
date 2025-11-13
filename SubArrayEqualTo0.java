public class SubArrayEqualTo0 {
    void subArray(int [] arr){
        int n = arr.length;
        int sum = 0;
        int flag = 0;
        for(int i = 0; i < n-1; i++){
            for (int j = i+1; j <= n-1; j++){
                sum = arr[i] + arr[j];
                if (sum == 0 ){
                    flag = 1;
                    System.out.println("subarray 0 is possible");
                    break;
                }
            }
        }
        if (flag == 0){
            System.out.println("subarray 0 is not possible");
        }
    }
    public static void main(String[] args) {
        SubArrayEqualTo0 obj = new SubArrayEqualTo0();
        obj.subArray(new int[]{2, 2, -1, 1, 8});

    }
}
