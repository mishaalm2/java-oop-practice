public class DateAndTime {

    private int month;
    private int day;
    private int year;
    private int hour;
    private int minute;
    private int second;

    public DateAndTime(int month, int day, int year, int hour, int minute, int second) {
        setDate(month, day, year);
        setTime(hour, minute, second);
    }

    public DateAndTime() {
        this(1, 1, 2000, 0, 0, 0);
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public int getYear() {
        return year;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int value) {
        if (value < 0 || value > 23) {
            this.hour = 0;
            return;
        }
        this.hour = value;
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int value) {
        if (value < 0 || value > 59) {
            this.minute = 0;
            return;
        }

        this.minute = value;
    }

    public int getSecond() {
        return second;
    }

    public void setSecond(int value) {
        if (value < 0 || value > 59) {
            this.second = 0;
            return;
        }

        this.second = value;
    }

    public void setDate(int theMonth, int theDay, int theYear) {
        this.year = checkYear(theYear);
        this.month = checkMonth(theMonth);
        this.day = checkDay(theDay);

        if (theMonth < 0 || theMonth > 12) {
            this.month = 1;
        }

        if (theDay < 0 || theDay > 31) {
            this.day = 1;
        }

        if (theYear < 0) {
            this.year = 2000;
        }
    }

    public void setTime(int h, int m, int s) {
        setHour(h);
        setMinute(m);
        setSecond(s);
    }

    private int checkMonth(int testMonth) {
        if (testMonth < 1 || testMonth > 12) {
            return 1;
        }

        return testMonth;
    }

    private int checkYear(int testYear) {
        if (testYear < 0) {
            return 1;
        }

        return testYear;
    }

    private boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    private int checkDay(int testDay) {
        int[] daysInMonth = {
                31, // Jan
                isLeapYear(year) ? 29 : 28, // Feb
                31, // Mar
                30, // Apr
                31, // May
                30, // Jun
                31, // Jul
                31, // Aug
                30, // Sep
                31, // Oct
                30, // Nov
                31  // Dec
        };

        if (month < 1 || month > 12) month = 1;

        int maxDay = daysInMonth[month - 1];
        return (testDay >= 1 && testDay <= maxDay) ? testDay : 1;
    }

    public String toUniversalString() {
        return String.format("%02d/%02d/%04d %02d:%02d:%02d", checkMonth(month), checkDay(day), checkYear(year), hour, minute, second);
    }

}
