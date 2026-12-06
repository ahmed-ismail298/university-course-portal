import java.util.ArrayList;

public class Professor extends Person {

    private String department;
    private ArrayList<String> coursesTaught;

    Professor(String name, int uniId, String email, String department){

        super(name, uniId, email);
        setDepartment(department);
        this.coursesTaught = new ArrayList<>();

    }

    void setDepartment(String department){
        this.department = department;
    }

    String getDepartment(){
        return this.department;
    }

    ArrayList<String> getCourseCodes(){
        return this.coursesTaught;
    }

    void addCourseCode(String code){
        if(getCourseCodes().contains(code)){
            throw new IllegalArgumentException("Dont Add DUPLICATE COURSES!");
        }
        getCourseCodes().add(code);
    }

    void dropCourseCode(String code){
        if(!(getCourseCodes().contains(code))){
            throw new IllegalArgumentException("You dont teach this course!");
        }
        getCourseCodes().remove(code);
    }

    @Override
    public String toString(){
        return super.toString() + ", Department: " + getDepartment() + ".\nCourses currently teaching: " + (getCourseCodes().isEmpty()? "None at the time." : getCourseCodes());
    }
}
