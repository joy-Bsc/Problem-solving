package areaShape;

public class Sphere extends Shape{

    Sphere(double radius) {
        super(radius);
    }

    @Override
    public double CalculateArea() {
        return 4 * Math.PI * Math.pow(getRadius(),2);
    }

    @Override
    public double CalculateVolume() {
        return Math.PI * Math.pow(getRadius(),3);
    }
}
