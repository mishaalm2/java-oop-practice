 class Manager extends Employee {

    private String department;
    private String teamSize;

    public Manager(String name, int age, String employeeId, double salary, String department, String teamSize) {
        super(name, age, employeeId, salary);
        this.department = department;
        this.teamSize = teamSize;
    }

    public void giveRaise(Employee emp, double raiseAmount) {
        emp.salary += raiseAmount;
    }

    @Override
    public String describe() {
        return super.describe() + " | Dept: " + department + " | Team: " + teamSize;
    }
}
