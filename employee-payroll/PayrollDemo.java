public class PayrollDemo {
public static void main(String[] args) {
Employee e = new Employee("Ali",3000);
System.out.println("The Employee's Salary: " + e.calculateSalary());
Manager m = new Manager("DALIA", 5000, 123, "HR");
 m.display();
 System.out.println("Project bonus: "+ m.projectBonus(600));
 
	}
}
