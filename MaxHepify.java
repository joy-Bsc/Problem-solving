public class MaxHepify {
    int left(int i) {
        return 2 * i + 1;
    }

    int right(int i) {
        return 2 * i + 2;
    }

    void maxHepify(int[] arr , int heap_size ,int i) {
        int l , r , largest,t;
         l = left(i);
         r = right(i);

        if(l < heap_size && arr[l] > arr[i]) {
            largest = l;
        }
        else{
            largest = i;
        }
        if(r < heap_size && arr[r] > arr[largest]) {
            largest = r;
        }
        if(largest != i){
            t = arr[i];
            arr[i] = arr[largest];
            arr[largest] = t;

            maxHepify(arr, heap_size , largest);
        }
    }
    void buildMaxHeap(int[] arr , int heap_size ) {
        int i;
        for(i=heap_size/2 -1 ; i>=0 ; i--) {
            maxHepify(arr, heap_size , i);
        }
    }
    public static void main(String[] args) {
          MaxHepify mh = new MaxHepify();
        int[] arr = {3, 19, 1, 14, 8, 7};
         mh.buildMaxHeap(arr , arr.length);

        System.out.println("Max Heap");
         for(int num : arr){
             System.out.print(num + " ");

         }



    }
}
