package inheritance;
class ManagingDirector{
    String MDName= "AAA";

     ManagingDirector() {
         System.out.println("Inside Managing Director Constructor");
    }
    public void func(){
         System.out.println("Inside Managing Director func");
    }
}
class Manager extends ManagingDirector{
    String ManagerName= "BBB";
    Manager() {
        System.out.println("Inside Manager Constructor");
    }
    @Override
    public void func(){
        System.out.println("Inside Manager func");
    }
}
class Accountant extends Manager{
    String AccountantName= "CCC";
    Accountant() {
        System.out.println("Inside Accountant Constructor");
    }
     @Override
    public void func(){
        System.out.println("Inside Accountant func");
     }
}
public class Multilevel {
    public static void main(String[] args) {
       Accountant a = new Accountant();

       Manager manager = a;
       manager.func();


    }
}
