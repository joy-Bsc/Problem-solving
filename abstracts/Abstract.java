package abstracts;
abstract class Cake{
    String cakeFlavor;
    abstract void addFlavor(String cakeFlavor);

    //concrete method

    void bakeCake(){
        System.out.println("Baking "+this.cakeFlavor+ " flavored cake");
    }
}
 class Chocolate extends Cake{

    @Override
    void addFlavor(String cakeFlavor) {
        System.out.println(" implimenting abstract class method as a concrete method");
        this.cakeFlavor = cakeFlavor;
    }
}
class Vanilla extends Cake{

    @Override
    void addFlavor(String cakeFlavor) {
        System.out.println(" implimenting abstract class method as a concrete method");
        this.cakeFlavor = cakeFlavor;
    }
}
public class Abstract {

    public static void main(String[] args) {
        Chocolate chocopie = new Chocolate();
        chocopie.addFlavor("Chocolate");
        chocopie.bakeCake();
        Vanilla vanilla = new Vanilla();
        vanilla.addFlavor("Vanilla");
        vanilla.bakeCake();

        Cake cake = new Cake() {
            @Override
            void addFlavor(String cakeFlavor) {
                System.out.println(" implimenting abstract class method as a concrete method");
                this.cakeFlavor  = cakeFlavor;
            }

        };
        cake.addFlavor("hazalenut");
        cake.bakeCake();
    }
}
