public class MaxMin {
    static int max(int a , int b){
        int max = (a+b + Math.abs(a-b))/2;
        return max ;


    }
    static int min(int a , int b){
        int min = (a+b - Math.abs(a-b))/2;
        return min ;
    }
    public static void main(String[] args) {
        System.out.println("Maximum: "+max(10,5));
        System.out.println(min(10,5));
    }
}
