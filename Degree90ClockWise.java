public class Degree90ClockWise {
    static void clockWise(int [][] arr){
        int n = arr.length;
        int m = arr[0].length;
        for (int i =0 ; i < n ; i++){
            for(int j = i+1 ; j < m ; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        for (int i =0 ; i < n ; i++){
            int start = 0 ;
            int end = n-1 ;
            while (start < end){
                int temp = arr[i][start];
                arr[i][start] = arr[i][end];
                arr[i][end] = temp;
                start++;
                end--;
            }
        }
        for (int i =0 ; i < n ; i++){
            for (int j = 0 ; j < m ; j++){
                System.out.print(arr[i][j] + " ");

            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int[][] mat = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        clockWise(mat);

    }
}
