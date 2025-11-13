public class QuadraticEquation {
    void quadraticEquation(int a, int b, int c) {
        if(a == 0){
            System.out.println("Invalid");
        }
        int d = b * b - 4 * a * c;
        double sqrt_Val = Math.sqrt(d);
        if(d > 0){
            double e = (-b + sqrt_Val) / (2 * a);
            double f = (-b - sqrt_Val) / (2 * a);
            System.out.println("Roots are real and Different");
            System.out.println("Values are : " +e );
            System.out.println(f);
        }
        else if(d == 0){

            double e = (-b) / (2 * a);
            System.out.println("Roots are real and Equal");
            System.out.println("Values are : " +e);

        }
        else {
             double e = (-b) / (2 * a);
             double f  = sqrt_Val / (2 * a);
             System.out.println("Roots are complex");

             System.out.println("Values are : " +e );
            System.out.println(f);

        }

    }
    public static void main(String[] args) {
         QuadraticEquation quadraticEquation = new QuadraticEquation();
         quadraticEquation.quadraticEquation(1,-16,1);

    }
}
