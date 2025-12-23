public class Employee {
private String name;
private int salary;
public Employee(String theName, int theSalary) {
	this.name = theName;
	this.salary = theSalary;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public void setSalary(int salary) {
	this.salary = salary;
}
public int getSalary() {
	return salary;
}
public int calculateSalary() {
	return salary * 12;
}
}
