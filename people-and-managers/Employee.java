class Employee extends Person {

    protected String employeeId;
    protected double salary;

    public Employee(String name, int age, String employeeId, double salary) {
        super(name, age);

        this.employeeId = employeeId;
        this.salary = salary;
    }

    @Override
    public String describe() {
        return super.describe() + String.format("| ID: %s | Salary: %.2f", employeeId, salary);
    }

}
