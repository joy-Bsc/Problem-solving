public class Client {
    public static void main(String[] args) {
        Charecter tapos = new Charecter("tapos","male","business",100,100);
        tapos.moveLeft();
        tapos.ability();
        tapos.setName("tapoos");
        System.out.println(tapos.getName());
        tapos.moveLeft();

    }
}
