public class Triangle extends Shape {

    protected double height;
    protected double base;

    public Triangle(double height, double base) {
        super("Triangle");
        this.height = height;
        this.base = base;
    }

    @Override
    public double calculateArea() {
        return (height * base) / 2;
    }
}
