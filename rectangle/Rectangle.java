public class Rectangle {
    private double length;
    private double width;

    public void setLength(double len) {
        length = len;
    }
    public double getLength() {
        return length;
    }
    public void setWidth(double w) {
        width = w;
    }
    public double getWidth() {
        return width;
    }
    public double getArea() {
        return length * width;
    }
}
