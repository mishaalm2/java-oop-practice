public class StaffDemo {

    public static void main(String[] args) {
        Person p = new Person("Jamal", 19);
        System.out.println(p.describe());

        Employee e = new Employee("Mishaal", 21, "1001", 50000);
        System.out.println(e.describe());

        Manager m = new Manager("Mohammad", 20, "1002", 7000.83434, "IT", "10");
        System.out.println(m.describe());

        m.giveRaise(e, 5000);
        System.out.println(e.describe());
    }
}
