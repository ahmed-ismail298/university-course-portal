import java.util.ArrayList;

public class Student extends Person {

    private double gpa;
    private ArrayList<String> enrolledCourses;
    private ArrayList<Gradable> gradables;

    Student(String name, int uniId, String email, double gpa){
        super(name, uniId, email);
        setGPA(gpa);
        this.enrolledCourses = new ArrayList<>();
        this.gradables = new ArrayList<>();
    }

    void setGPA(double gpa){

        if(gpa < 0.0 || gpa > 4.0){
            throw new IllegalArgumentException("GPA out of the (0.0 - 4.0) range!");
        }
        this.gpa = gpa;
    }

    double getGPA(){
        return this.gpa;
    }

    ArrayList<String> getCourseCodes(){
        return this.enrolledCourses;
    }

    void addCourseCode(String code){
        if(getCourseCodes().contains(code)){
            throw new IllegalArgumentException("Dont Add DUPLICATE COURSES!");
        }
        getCourseCodes().add(code);
    }

    void dropCourseCode(String code){
        if(!(getCourseCodes().contains(code))){
            throw new IllegalArgumentException("You dont have that course!");
        }
        getCourseCodes().remove(code);
    }

    ArrayList<Gradable> getGradables(){
        return this.gradables;
    }

    void addGradable(Gradable test){
        if(getGradables().contains(test)){
            throw new IllegalArgumentException("Dont Add DUPLICATE TESTS!");
        }
        getGradables().add(test);
    }


    @Override
    public String toString(){
        return super.toString() + ", GPA: " + getGPA() + ".\nCourses Attended: " + (getCourseCodes().isEmpty()? "No courses enrolled." : getCourseCodes());
    }
}
