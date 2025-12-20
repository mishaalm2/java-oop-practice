public class Manager extends Employee implements Payable {
    private int number;
    private String department;
    public Manager(String name, int salary, int number, String department) {
        super(name, salary);
        this.number = number;
        this.department = department;
    }
    public void setNumber(int number) {
        this.number = number;
    }
    public int getNumber() {
        return number;
    }
    public int calculateSalary() {
        return getSalary();
    }
    public int projectBonus(int bonus) {
        return calculateSalary() + bonus;
    }
    public void display() {
        System.out.println(getName());
        System.out.println(getSalary());
        System.out.println(number);
        System.out.println(department);
    }
}
