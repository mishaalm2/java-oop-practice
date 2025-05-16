public class Triangle {
    private double base;    // base of triangle
    private double height;  // height of triangle

    // Constructor to set base and height when creating object
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    // Setters to change values later if needed
    public void setBase(double base) {
        this.base = base;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    // Getters to read values
    public double getBase() {
        return base;
    }

    public double getHeight() {
        return height;
    }

    // Method to calculate the area
    public double computeArea() {
        return 0.5 * base * height;
    }
}
