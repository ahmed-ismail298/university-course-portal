public class Exam implements Gradable {

    private String subject;
    private double pointsEarned;
    private double totalPoints;

    Exam(String subject, double pointsEarned, double totalPoints){

        this.subject = subject;
        setTotalPoints(totalPoints);
        setPointsEarned(pointsEarned);
    }

    void setPointsEarned(double points){
        if(points < 0 || points > getTotalPoints()){
            throw new IllegalArgumentException("Points out of logical bounds!");
        }
        this.pointsEarned = points;
    }

    double getPointsEarned(){
        return this.pointsEarned;
    }

    void setTotalPoints(double points){
        if(points <= 0){
            throw new IllegalArgumentException("The full mark can be neither ZERO nor NEGATIVE!");
        }
        this.totalPoints = points;
    }

    double getTotalPoints(){
        return this.totalPoints;
    }

    String getSubject(){
        return this.subject;
    }


    @Override 
    public double percentage(){
        return (getPointsEarned() / getTotalPoints()) * 100;
        
    }

    @Override
    public boolean isPassing(){

        return percentage() >= 60;
    }

    @Override
    public String toString(){
        return "Subject: " + getSubject() + ", Percentage: " + percentage() + "(" + (isPassing()? "PASS)" : "FAIL)");
    }
}
