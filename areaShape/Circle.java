package areaShape;

public class Circle extends Shape{

    Circle(double radius) {
        super(radius);
    }

    @Override
    public double CalculateArea() {
        return Math.PI * Math.pow(getRadius(), 2);
    }

    @Override
    public double CalculateVolume() {
        return 0;
    }
}
