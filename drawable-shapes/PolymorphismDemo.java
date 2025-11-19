public class PolymorphismDemo {

    public static void main(String[] args) {

        Circle c = new Circle(20);
        c.draw();
        double area = c.calculateArea();
        c.displayInfo();
        System.out.println("Area of Circle is: " + area);

        Rectangle r = new Rectangle(20, 20);
        r.draw();
        double area2 = r.calculateArea();
        r.displayInfo();
        System.out.println("Area of Rectangle is: " + area2);


        Triangle t = new Triangle(30, 30);
        double area3 = t.calculateArea();
        t.displayInfo();
        System.out.println("Area of Triangle is: " + area3);
    }

}
