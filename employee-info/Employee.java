public class Employee {
    private String name;
    private int empId;
    private double salary;
    public Employee(String name, int empId, double salary) {
        this.name = name;
        this.empId = empId;
        this.salary = salary;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmpId(int empId) {
        this.empId = empId;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public String getName() {
        return name;
    }
    public int getEmpId() {
        return empId;
    }
    public double getSalary() {
        return salary;
    }
    public void displayInfo() {
        if (salary >= 0) {
            System.out.println("Employee Name: " + name);
            System.out.println("Employee ID: " + empId);
            System.out.println("Salary: " + salary);
        } else {
            System.out.println
("Invalid salary: Salary cannot be negative.");
        }
    }
}
