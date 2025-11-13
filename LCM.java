public class LCM {
    int lcm(int a, int b) {
        int result =( a>b ? a : b);
        while(result>0){
            if(result % a  == 0 && result % b  == 0){

                break;

            }
            ++result;
        }
        return result;
    }
    public static void main(String[] args) {
        LCM lcm = new LCM();
        System.out.println(lcm.lcm(15,25));

    }
}