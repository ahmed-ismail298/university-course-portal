public class LabProject implements Gradable {

    private String title;
    private double baseScore;
    private double penaltyPerDay;
    private int daysLate;

    LabProject(String title, double baseScore, double penaltyPerDay, int daysLate){

        this.title = title;
        setBaseScore(baseScore);
        setPenaltyPerDay(penaltyPerDay);
        setDaysLate(daysLate);
    }

    void setBaseScore(double score){
        if(score < 0 || score > 100){
            throw new IllegalArgumentException("Base score out of (0 - 100) range!");
        }
        this.baseScore = score;
    }

    double getBaseScore(){
        return this.baseScore;
    }

    void setPenaltyPerDay(double penalty){
        if(penalty < 0){
            throw new IllegalArgumentException("The penalty cant be NEGATIVE!");
        }
        this.penaltyPerDay = penalty;
    }

    double getPenaltyPerDay(){
        return this.penaltyPerDay;
    }

    String getTitle(){
        return this.title;
    }

    void setDaysLate(int daysLate){
        if(daysLate < 0){
            throw new IllegalArgumentException("You Can't be negative days late!");
        }
        this.daysLate = daysLate;
    }

    int getDaysLate(){
        return this.daysLate;
    }
    @Override 
    public double percentage(){

        double actualScore = getBaseScore() - (getDaysLate() * getPenaltyPerDay());
        if (actualScore < 0)
        {
            actualScore = 0;
        }
        
        return actualScore;
    }



    @Override
    public boolean isPassing(){

        return percentage() >= 60;

    }

    @Override
    public String toString(){
        return "Title: " + getTitle() + ", Actual Score: " + percentage() + "(" + (isPassing()? "PASS)" : "FAIL)");
    }

}
