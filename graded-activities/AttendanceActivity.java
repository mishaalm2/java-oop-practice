public class AttendanceActivity extends GradedActivity {

    private double missedDays;
    private double pointsPerDay;

    public AttendanceActivity(double maxPossibleScore, double missedDays) {
        super();

        this.missedDays = missedDays;

        this.pointsPerDay = maxPossibleScore / 20.0;

        double finalScore = maxPossibleScore - (missedDays * this.pointsPerDay);

        setScore(finalScore);
    }

    public double getPointsLost() {
        return missedDays * pointsPerDay;
    }
}
