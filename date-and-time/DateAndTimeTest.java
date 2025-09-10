import java.util.Scanner;

public class DateAndTimeTest {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DateAndTime dateTime;

        System.out.println("Enter the date and time");

        System.out.print("Month: ");
        int month = input.nextInt();

        System.out.print("Day: ");
        int day = input.nextInt();

        System.out.print("Year: ");
        int year = input.nextInt();

        System.out.print("Hours: ");
        int hour = input.nextInt();

        System.out.print("Minutes: ");
        int minute = input.nextInt();

        System.out.print("Seconds: ");
        int second = input.nextInt();

        dateTime = new DateAndTime(month, day, year, hour, minute, second);

        System.out.println("\nUniversal date and time: " + dateTime.toUniversalString());


    }
}
