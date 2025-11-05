public class AttendanceDemo {
    public static void main(String[] args) {

        AttendanceActivity attendance = new AttendanceActivity(100.0, 3.0);

        System.out.println("Points Lost: " + attendance.getPointsLost());
        System.out.println("Final Score: " + attendance.getScore());
        System.out.println("Letter Grade: " + attendance.getGrade());
    }
}
