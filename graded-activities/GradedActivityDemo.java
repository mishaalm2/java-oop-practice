public class GradedActivityDemo {

    public static void main(String[] args) {

        PassFailActivity pfActivity = new PassFailActivity();

        pfActivity.setScore(59.9);

        System.out.println(pfActivity.getGrade());

        pfActivity.setScore(60);

        System.out.println(pfActivity.getGrade());


        BonusActivity B = new BonusActivity(5);

        B.setScore(87.0);
        System.out.println(B.getGrade());
    }

}
