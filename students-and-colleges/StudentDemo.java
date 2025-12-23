public class StudentDemo {
    public static void main(String[] args) {
        Person p = new Person("Roan");
        p.writeOutput();

        System.out.println("Student's Information:");

        College c = new College();
        
        Student s1 = new Student("DALIA", 123, c);
        s1.writeOutput();

        Student s2 = new Student("Ahmed", 123, c);

        if (s1.equals(s2)) {
            System.out.println("EQUALS");
        } else {
            System.out.println("NOT EQUALS");
        }
    }
}
