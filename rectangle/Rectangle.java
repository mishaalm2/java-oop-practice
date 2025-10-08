public class Rectangle {
    private double length;
    private double width;

    public Rectangle(double width, double length) {
        setWidth(width);
        setLength(length);
    }

    public Rectangle() {
        this(0, 0);
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length < 0) {
            System.out.println("Negative height detected, setting to 0");
            length = 0;
        }
        this.length = length;
        System.out.println("Rectangle height set to " + length);
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width < 0) {
            System.out.println("Negative width detected, setting to 0");
            width = 0;
        }
        this.width = width;
        System.out.println("Rectangle width set to " + width);
    }

    public double getArea() {
        return width * length;
    }
}
