package abstracts;

import java.util.Random;

interface Test1{
    void foo();
    //default method in interface

    default int intNum(){
        Random rand = new Random();
         return  rand.nextInt(100);
    }
}
interface Test2 extends Test1{
    void boo();

    default double doubleNum(){
        Random rand = new Random();
        return  rand.nextDouble();
    }
}
class Test3 implements Test2{

    @Override
    public void boo() {
         System.out.println("boo");
    }


    @Override
    public void foo() {
      System.out.println("foo");
    }
    void print(){
        System.out.println("this is int num"+intNum());
        System.out.println("This is dotted num"+doubleNum());
    }

}
public class Interface2 {
    public static void main(String[] args) {
        Test3 obj = new Test3();
        obj.boo();
        obj.foo();
        obj.print();

        System.out.println(obj.intNum());
        System.out.println(obj.doubleNum());

        Test1 obj1 = new Test3();
        obj1.foo();
        obj1.intNum();


    }
}
