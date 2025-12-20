public class PayrollDemo {
    public static void main(String[] args) {
        Manager m = new Manager("Mishaal", 5000, 101, "CS");
        m.display();
        System.out.println(m.projectBonus(1000));
    }
}
