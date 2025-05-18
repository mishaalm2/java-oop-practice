
public class SalaryEmployee {
	
private String name;
private double salary;

public SalaryEmployee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}
public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public void displayInfo() {
	
	if (salary >= 0){
	System.out.println("Employee name" + name);
	System.out.println("Employee salary" + salary);
	
	} else { 
		System.out.println("Ivalid Salary: Salary should not be negative.");
	}
  }
}
