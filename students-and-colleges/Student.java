public class Student extends Person {
    private int number;
    private College collageName;
    public Student(String name, int theNumber, College collageName) {
        super(name);
        this.number = theNumber;
        this.collageName = new College(collageName);
    }
    public void setNumber(int number) {
        this.number = number;
    }
    public int getNumber() {
        return number;
    }
    @Override
    public void writeOutput() {
        super.writeOutput();
        System.out.println("Student's Number:" + number);
        System.out.println("Student's College: " + collageName.getName());
    }
    public boolean equals(Student otherStudent) {
        return this.hasSameName(otherStudent) &&
               this.number == otherStudent.number &&
               this.collageName.getName().equals(otherStudent.collageName.getName());
    }
}
