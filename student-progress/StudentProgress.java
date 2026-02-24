public class StudentProgress {

    private String name;
    private String study;
    private int percentage;
    private double gpa;

    public StudentProgress(String n, String s, int p, double g){
        name = n;
        study = s;
        percentage = p;
        gpa = g;

    }
    @Override
    public String toString(){
        return "\nyour name is: " +  name + "\nHe is studying: " + study +
                "\nCurrent percentage is: " + percentage+"%" + "\nCurrent GPA is: " + gpa+"/4.0";

    }
}
