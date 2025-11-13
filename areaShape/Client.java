package areaShape;

public class Client {
    public static void main(String[] args) {
        Circle c = new Circle(2);
        Sphere s = new Sphere(2);
        System.out.println("Circle Area : "+c.CalculateArea());
        System.out.println("Circle Volume : "+c.CalculateVolume());

        System.out.println("Sphere Area : "+s.CalculateArea());
        System.out.println("Sphere Volume : "+s.CalculateVolume());

    }
}
