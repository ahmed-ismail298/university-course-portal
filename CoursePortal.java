import java.util.*;
public class CoursePortal {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        boolean isRunning = true;
        int choice = 0;

        ArrayList<Person> people = new ArrayList<>();

        while(isRunning){
            System.out.println("*****************************************");
            System.out.println("  Welcome to the AZU digital interface!  ");
            System.out.println("*****************************************");
            System.out.println("1.Add a new Personal(Student or Professor");
            System.out.println("2.Course Management");
            System.out.println("3.Add Gradable");
            System.out.println("4.Print Personal");
            System.out.println("5.Print Gradable");
            System.out.println("6.Exit!");
            System.out.println();
            System.out.print("Choose ");
            try{
                choice = Integer.parseInt(scan.nextLine());
                switch(choice){
                    case 1 -> {
                        try{
                            System.out.println("Choose 1 for Student 2 for Professor");
                            int role = Integer.parseInt(scan.nextLine());
                            switch(role){
                                case 1 -> {
                                    String name;
                                    int id;
                                    String email;
                                    double gpa;
                                    System.out.print("Enter Student name: ");
                                    name = scan.nextLine();
                                    System.out.print("Enter Student University Id: ");
                                    id = Integer.parseInt(scan.nextLine());
                                    System.out.print("Enter Student Email: ");
                                    email = scan.nextLine();
                                    System.out.print("Enter Student GPA: ");
                                    gpa = Double.parseDouble(scan.nextLine());

                                    people.add(new Student(name, id, email, gpa));

                                }
                                case 2 -> {
                                    String name;
                                    int id;
                                    String email;
                                    String department;
                                    System.out.print("Enter Professor name: ");
                                    name = scan.nextLine();
                                    System.out.print("Enter Professor University Id: ");
                                    id = Integer.parseInt(scan.nextLine());
                                    System.out.print("Enter Professor Email: ");
                                    email = scan.nextLine();
                                    System.out.print("Enter Professor Department: ");
                                    department = scan.nextLine();

                                    people.add(new Professor(name, id, email, department));
                                }
                                default ->  System.out.println("Please choose either 1 or 2");
                            }
                        }
                        catch(NumberFormatException e){
                            System.out.println("Invalid number format! Please enter digits only.");
                        }

                    }
                    case 2 -> {
                        try{
                            System.out.println("Choose 1 for Student 2 for Professor");
                            int role = Integer.parseInt(scan.nextLine());
                            switch(role){
                                case 1 -> {
                                    int id;
                                    String code;
                                    int operation;
                                    System.out.print("Enter Student University Id: ");
                                    id = Integer.parseInt(scan.nextLine());
                                    System.out.print("Enter Course Code: ");
                                    code = scan.nextLine();
                                    System.out.print("1 to add, 2 to drop: ");
                                    operation = Integer.parseInt(scan.nextLine());
                                    boolean isFound = false;
                                    for(Person p : people)
                                    {
                                        if(p.getId() == id && p instanceof Student s){
                                            isFound = true;
                                            switch(operation){
                                                case 1 -> s.addCourseCode(code);
                                                case 2 -> s.dropCourseCode(code);
                                                default -> System.out.println("Please choose either 1 or 2");
                                            }
                                        }
                                    }

                                    if(!(isFound)){
                                        System.out.println("No Student found with ID: " + id);
                                    }
                                }
                                case 2 -> {
                                    int id;
                                    String code;
                                    int operation;
                                    System.out.print("Enter Professor University Id: ");
                                    id = Integer.parseInt(scan.nextLine());
                                    System.out.print("Enter Course Code: ");
                                    code = scan.nextLine();
                                    System.out.print("1 to add, 2 to drop: ");
                                    operation = Integer.parseInt(scan.nextLine());
                                    boolean isFound = false;
                                    for(Person p : people)
                                    {
                                        if(p.getId() == id && p instanceof Professor prof){
                                            isFound = true;
                                            switch(operation){
                                                case 1 -> prof.addCourseCode(code);
                                                case 2 -> prof.dropCourseCode(code);
                                                default -> System.out.println("Please choose either 1 or 2");
                                            }
                                        }
                                    }

                                    if(!(isFound)){
                                        System.out.println("No Professor found with ID: " + id);
                                    }
                                }
                                default ->  System.out.println("Please choose either 1 or 2");
                            }
                        }
                        catch(NumberFormatException e){
                            System.out.println("Invalid number format! Please enter digits only.");
                        }


                    }
                    case 3 -> {
                        try{
                            System.out.println("Choose 1 for Exams 2 for Lab Projects");
                            int test = Integer.parseInt(scan.nextLine());
                            switch(test){
                                case 1 -> {
                                    int id;
                                    String subject;
                                    double points;
                                    double total;
                                    System.out.print("Enter Student University Id: ");
                                    id = Integer.parseInt(scan.nextLine());
                                    System.out.print("Enter the subject of the exam: ");
                                    subject = scan.nextLine();
                                    System.out.print("Enter Points Earned: ");
                                    points = Double.parseDouble(scan.nextLine());
                                    System.out.print("Enter Exam Total: ");
                                    total = Double.parseDouble(scan.nextLine());
                                    boolean isFound = false;
                                    for(Person p : people)
                                    {
                                        if(p.getId() == id && p instanceof Student s){
                                            isFound = true;
                                            s.addGradable(new Exam(subject, points, total));
                                            }
                                        
                                    }

                                    if(!(isFound)){
                                        System.out.println("No Student found with ID: " + id);
                                    }
                                }
                                case 2 -> {
                                    int id;
                                    String title;
                                    double baseScore;
                                    double penaltyPerDay;
                                    int daysLate;
                                    System.out.print("Enter Student University Id: ");
                                    id = Integer.parseInt(scan.nextLine());
                                    System.out.print("Enter the project title: ");
                                    title = scan.nextLine();
                                    System.out.print("Enter Base Score: ");
                                    baseScore = Double.parseDouble(scan.nextLine());
                                    System.out.print("Enter Penalty per day delay: ");
                                    penaltyPerDay = Double.parseDouble(scan.nextLine());
                                    System.out.print("Enter the number of days late: ");
                                    daysLate = Integer.parseInt(scan.nextLine());
                                    boolean isFound = false;
                                    for(Person p : people)
                                    {
                                        if(p.getId() == id && p instanceof Student s){
                                            isFound = true;
                                            s.addGradable(new LabProject(title, baseScore, penaltyPerDay, daysLate)); 
                                        }
                                    }

                                    if(!(isFound)){
                                        System.out.println("No Student found with ID: " + id);
                                    }
                                }
                                default ->  System.out.println("Please choose either 1 or 2");
                            }
                        }
                        catch(NumberFormatException e){
                            System.out.println("Invalid number format! Please enter digits only.");
                        }

                    }
                    case 4 -> {
                        for(Person person : people){
                            System.out.println(person);
                        }
                    }
                    case 5 -> {
                        int id;
                        System.out.print("Enter Student University Id: ");
                        id = Integer.parseInt(scan.nextLine());
                        boolean isFound = false;
                        for(Person p : people)
                        {
                            if(p.getId() == id && p instanceof Student s){
                                isFound = true;
                                for(Gradable gradable : s.getGradables()){
                                    System.out.println(gradable);
                                }
                                            
                            }
                        }

                        if(!(isFound)){
                            System.out.println("No Student found with ID: " + id);
                        }
                    }
                    case 6 -> {
                        isRunning = false;
                        System.out.println("************************************************");
                        System.out.println(" Thank you for using the AZU digital interface! ");
                        System.out.println("************************************************");
                    }

                    default -> System.out.println("Please choose a number in range (1 - 6)");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Please choose a NUMBER in range (1 - 6)");
            }
            catch(IllegalArgumentException e){
                System.out.println("Error: " + e.getMessage());
            }



            
        }
        scan.close();
    }
}
