public class Charecter {
    private String name;
    private  String gender;
    private  String ability;
    private  int strength;
    private  int health;


    public Charecter(String nam , String gen , String ab , int str , int heal ){
        name = nam;
        gender = gen;
        ability = ab;
        strength = str;
        health = heal;
    }
    //method overloading

    public Charecter(){
        System.out.println("no data found");
    }

    public Charecter (String nam , String gen){
        System.out.println("two data found");
        name = nam;
        gender = gen;
    }

     public void ability(){
        System.out.println("I am : "+ability);
     }
     public void ability(String specialAbility){
         System.out.println(name+ "is " + specialAbility);
     }
    public void moveAhead(){
        System.out.println(name+" This is moving ahead");
    }
    public void attack(){
        System.out.println("This is attacking");
    }
    public void defend(){
        System.out.println("This is defending");
    }
    public void moveRight(){
        System.out.println("This is moving right");
    }
    public void moveLeft(){
        System.out.println(name+" This is moving left");
    }

    //setter getter method


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        Charecter joy = new Charecter("joy","male","typing",100 ,100);
        Charecter sharna = new Charecter("sharna","female","reading",100 ,100);
        Charecter n = new  Charecter();
        Charecter riya = new Charecter("riya","female");
          joy.ability();
          joy.ability("kicking");
          sharna.ability();

        joy.moveLeft();
        sharna.moveLeft();
        riya.moveLeft();

    }
}
