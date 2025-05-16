public class TriangleTest {
    public static void main(String[] args) {
        // Create Triangle with base 5.0 and height 10.0
      Triangle t = new Triangle(5.0, 10.0);
        t.setBase(6.0);
        t.setHeight(12.0);
        System.out.println("Area of Triangle: " + t.computeArea());
    }
}
