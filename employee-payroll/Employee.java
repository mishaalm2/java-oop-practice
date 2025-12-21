public class Employee {
    private String name;
    private int salary;

    public Employee(String theName, int theSalary) {
        name = theName;
        salary = theSalary;
    }
    public void setName(String newName) {
        name = newName;
    }
    public String getName() {
        return name;
    }
    public void setSalary(int newSalary) {
        salary = newSalary;
    }
    public int getSalary() {
        return salary;
    }
    public int calculateSalary() {
        return salary * 12;
    }
}
