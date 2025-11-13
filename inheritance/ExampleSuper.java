package inheritance;
 class Animal2{
     String color;
     String weight;
     String sound;

     public Animal2(String color, String weight, String sound) {
         System.out.println("this is from constructor 1");
         this.color = color;
         this.weight = weight;
         this.sound = sound;
     }
     public Animal2(Animal2 animal2){
         System.out.println("this is from constructor 2");
         this.color = animal2.color;
         this.weight = animal2.weight;
         this.sound = animal2.sound;
     }
     public Animal2(){
         System.out.println("this is from constructor 3");
         color = "red";
         weight = "200kg";
         sound = "woof";
     }
     public void makeSound(){
         System.out.println(this.sound);
     }
 }
  class Horse2 extends Animal2{
    private String topSpeed;

      public Horse2(String color, String weight, String sound, String topSpeed) {
          super(color, weight, sound);
          this.topSpeed = topSpeed;
          System.out.println("this is from constructor 4");
      }
      public Horse2(Horse2 horsie){
          super(horsie);
          this.topSpeed = horsie.topSpeed;
          System.out.println("this is from constructor 5");
      }
      public Horse2(){
          super();
          System.out.println("this is from constructor 6");

          this.topSpeed = "200km/h";
      }
      public void TopSpeed(){
          System.out.println(this.topSpeed);
      }

      @Override
      public String toString() {
          return "Horse2{" +
                  "color='" + color + '\'' +
                  ", weight=" + weight +
                  ", sound='" + sound + '\'' +
                  ", topSpeed=" + topSpeed +
                  '}';
      }

      }


public class ExampleSuper {
    public static void main(String[] args) {
      Horse2 h1= new Horse2("black","300kg","Horse sound","300km/h");
      Horse2 h2 = new Horse2();
      Horse2 h3 = new Horse2(h1);
        System.out.println(h1);
        System.out.println(h2);
        System.out.println(h3);
    }
}
