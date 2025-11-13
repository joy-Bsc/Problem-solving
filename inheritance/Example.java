package inheritance;

 class Animal{
 String color;
 String weight;
 String sound;

     public Animal(String color, String weight, String sound) {
         this.color = color;
         this.weight = weight;
         this.sound = sound;
     }
     public Animal(Animal animal) {
         this.color = animal.color;
         this.weight = animal.weight;
         this.sound = animal.sound;
     }
     public Animal() {
         this.color = "red";
         this.weight = "200kg";
         this.sound = "making sound";
     }

     public  void makeSound() {
         System.out.println(this.sound);
     }

 }
class Horse extends Animal{
     private String topSpeed;

    public Horse(String color, String weight, String sound, String topSpeed) {
        this.color = color;
        this.weight = weight;
        this.sound = sound;
        this.topSpeed = topSpeed;
    }
    public void showTopSpeed() {
        System.out.println(topSpeed);
    }
}
public class Example {
    public static void main(String[] args) {
     Horse horse = new Horse("brown", "200kg", "horse sound", "200km/h");
        System.out.println(horse.color);
        horse.showTopSpeed();

        Animal animal = new Animal("black","250kg","weird");
        System.out.println(animal.color);

        Animal animal2 = new Horse("white","300kg","horse2 sound", "200km/h");
        System.out.println(animal2.color);

       // Horse horse2 = new Animal()

    }
}
