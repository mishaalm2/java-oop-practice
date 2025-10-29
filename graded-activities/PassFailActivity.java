public class PassFailActivity extends GradedActivity {

    @Override
    public char getGrade() {
        if(getScore() >= 60){
            return 'P';
        }

        return 'F';
    }
}
