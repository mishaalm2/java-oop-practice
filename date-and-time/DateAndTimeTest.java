import java.util.Scanner;

public class DateAndTimeTest {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the data and time:");
        System.out.print("Month: ");
        int month = scan.nextInt();

        System.out.print("Day: ");
        int day = scan.nextInt();

        System.out.print("Year: ");
        int year = scan.nextInt();

        System.out.println("Enter time:");

        System.out.print("Hour: ");
        int hour = scan.nextInt();

        System.out.print("Minutes: ");
        int minute = scan.nextInt();

        System.out.print("Seconds: ");
        int second = scan.nextInt();

        var dt = new DateAndTime(month, day, year, hour, minute, second);
        System.out.println(dt.toUniversalString());

    }

}
