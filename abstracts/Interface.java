package abstracts;

interface Robot{
    void walk();
    void talk(String keyword);

    int arams = 2;
    int legs = 2;
}
class BuilderRobot implements Robot {

    @Override
    public void walk() {
        System.out.println("Builder Robot can walk");
    }

    @Override
    public void talk(String keyword) {
        System.out.println("Builder Robot saying " + keyword);

    }
}
class  FighterRobot implements Robot {

    @Override
    public void walk() {
         System.out.println("FighterRobot can walk");
    }

    @Override
    public void talk(String keyword) {
         System.out.println("FighterRobot saying " + keyword);
    }
}
public class Interface {
    public static void main(String[] args) {
        BuilderRobot robot = new BuilderRobot();
        robot.walk();
        robot.talk("I am building Robot");

        FighterRobot fighter = new FighterRobot();
        fighter.walk();
        fighter.talk("I am  Fighter Robot");

        System.out.println(Robot.arams);
    }
}
