public class DateAndTime {
    private int month;
    private int day;
    private int year;
    private int hour;
    private int minute;
    private int second;

    public DateAndTime() {
        this(1, 1, 2000, 0, 0, 0);
    }

    public DateAndTime(int month, int day, int year, int hour, int minute, int second) {
        setYear(year);
        setMonth(month);
        setDay(day);
        setHour(hour);
        setMinute(minute);
        setSecond(second);
    }

    public void setDate(int theMonth, int theDay, int theYear) {
        setYear(theYear);
        setMonth(theMonth);
        setDay(theDay);
    }

    public void setTime(int h, int m, int s) {
        setHour(h);
        setMinute(m);
        setSecond(s);
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = checkYear(year);
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = checkMonth(month);
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = checkDay(day);
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = checkHour(hour);
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
        this.minute = checkMinute(minute);
    }

    public int getSecond() {
        return second;
    }

    public void setSecond(int second) {
        this.second = checkSecond(second);
    }

    private int checkYear(int testYear) {
        if (testYear > 0) {
            return testYear;
        }
       return 1;
    }

    private int checkMonth(int testMonth) {
        if (testMonth > 0 && testMonth <= 12) {
            return testMonth;
        }
       return 1;
    }

    private int checkDay(int testDay) {
        int[] daysPerMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (testDay > 0 && testDay <= daysPerMonth[this.month]) {
            return testDay;
        }

        if (this.month == 2 && testDay == 29 && (this.year % 400 == 0 || (this.year % 4 == 0 && this.year % 100 != 0))) {
            return testDay;
        }

        return 1;
    }

    private int checkHour(int testHour) {
        if (testHour >= 0 && testHour < 24) {
            return testHour;
        }
        throw new IllegalArgumentException("Hour must be 0-23");
    }

    private int checkMinute(int testMinute) {
        if (testMinute >= 0 && testMinute < 60) {
            return testMinute;
        }
        throw new IllegalArgumentException("Minute must be 0-59");
    }

    private int checkSecond(int testSecond) {
        if (testSecond >= 0 && testSecond < 60) {
            return testSecond;
        }
        throw new IllegalArgumentException("Second must be 0-59");
    }

    public String toUniversalString() {
        return String.format("%02d/%02d/%04d: %02d:%02d:%02d",
                getMonth(), getDay(), getYear(), getHour(), getMinute(), getSecond());
    }
}
