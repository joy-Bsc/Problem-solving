public class Problem2 {
    void Prime(int n) {
        int count = 0;
        if(n< 0){
            System.out.println("This number is negative and not prime");
        }
        else{
            for(int i = 1 ; i<= n ; i++){
                if(n%i == 0){
                    count++;


            }
        }
            if(count > 2){
                System.out.println("This number is not prime");
            }
            else{
                System.out.println("This number is prime");
            }
        }
    }
    public static void main(String[] args) {
           Problem2 problem = new Problem2();
           problem.Prime(91);

    }
}
