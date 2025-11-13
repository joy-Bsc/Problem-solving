public class StaticFinal {
    //static variable
    static int a = 10 , b = 20;

    int x=40;
    String file = "image.jpg";

    //final keyword

    final String fileName = "joy.logo";

    //using static variable in nonstatic method
    public int sum(){
        file = "image2.jpg";
        //fileName ="joy2.jpg"
        System.out.println(file);
        return a*b+x;

    }
    //non static block
    {
        int y =10;
        System.out.println("from non static block: "+y);
    }

    //static block

    static {
        int z = 20;
        System.out.println("from static block: "+z);

    }

    //static method
    static void staticf(int arg){
        System.out.println("static a "+a );
        System.out.println("static b "+b );
        System.out.println("static arg "+arg);
        System.out.println("result: "+(arg+a+b));


    }

    public static void main(String[] args) {
        StaticFinal sf = new StaticFinal();
        System.out.println(a);
        System.out.println(sf.sum());
        staticf(50);
    }
}
