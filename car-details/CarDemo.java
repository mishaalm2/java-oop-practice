public class CarDemo {
    public static void main(String[] args) {


        Car car1 = new Car("Ford", "Mustang", 2018, "Yellow");
        Car car2 = new Car("Honda", "Accord", 2013, "Blue");

        System.out.println(car1.color + " " + car1.year + " " + car1.make + " " + car1.model);

        System.out.println(car1);
        System.out.println(car2);

    }
}
