public class StudentEnrollmentDemo {
    public static void main(String[] args) {

        Student student1 = new Student("Spongebob", 12, 2.0);
        Student student2 = new Student("Patrick", 22, 3.5);

        String[] dudes = {"Spongebob", "patrick", "Mr Krabs"};

        for(String dude : dudes) {
            System.out.println(dude);
            //for(int i = 0; i < s.length; i++)
            //System.out.println(s[i]);
        }

        System.out.println("\n|--- INFORMATION OF STUDENT ( 1 ) ---|");
        System.out.println("His name is: " + "( " + student1.name + " ).");
        System.out.println("His age is: " + "( " + student1.age + " ).");
        System.out.println("His gpa is: " + "( " + student1.gpa + " / 4.0" + " ).");
        System.out.println("Is he enrolled? " + "( "+ student1.isEnrolled + " ).\n");

        System.out.println("|--- INFORMATION OF STUDENT ( 2 ) ---|");
        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.gpa);
        System.out.println(student2);
    }
}
