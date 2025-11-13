package areaShape;

abstract class Shape implements Area,Volume {
     private  double radius;

     Shape(double radius) {
        this.radius = radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double CalculateArea() {
        return 0;
    }

    @Override
    public double CalculateVolume() {
        return 0;
    }
}
