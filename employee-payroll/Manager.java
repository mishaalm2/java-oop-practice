public class Manager extends Employee implements Payable {
	private int number;
    private String department;
	public Manager(String theName, int theSalary, int number, String department) {
		super(theName, theSalary);
		this.number = number;
		this.department = department;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public int getNumber() {
		return number;
	}
	@Override
	public int calculateSalary() {
		return super.calculateSalary() + 300;
	}
	@Override
	public int projectBonus(int bonus) {
		setSalary(calculateSalary() + bonus);
		return getSalary();
	}
	@Override
	public void display() {
		System.out.println("The Manager's Information; ");
		System.out.println("Name: " + getName());
		System.out.println("Number: " + getNumber());
		System.out.println("Department: " + department);
		System.out.println("Salary: " + calculateSalary());
	}
}
