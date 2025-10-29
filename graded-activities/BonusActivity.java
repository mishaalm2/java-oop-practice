public class BonusActivity extends GradedActivity {

    private double bonusPoints;

    public BonusActivity(double bonusPoints) {
        this.bonusPoints = bonusPoints;
    }

    @Override
    public void setScore(double s) {
        double total = s + bonusPoints;
        super.setScore(total);
    }


}
