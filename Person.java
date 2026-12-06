import java.util.ArrayList;

public abstract class Person {

    private static ArrayList<Integer> usedIds = new ArrayList<>();
    private String name;
    private int uniId;
    private String email;

    Person(String name, int uniId, String email){
    
        this.name = name;
        setEmail(email);
        setId(uniId);
    }

    @Override 
    public String toString(){

        return "name: " + getName() + ", uniId: " + getId() + ", email: " + getEmail();
    }

    void setId(int id){

        if(id < 0){
            throw new IllegalArgumentException("An Id CAN'T be negative!");
        }

        if (usedIds.contains(id)) {
            throw new IllegalArgumentException("University ID " + id + " is already taken!");
        }

        if (this.uniId != 0) {
            usedIds.remove(Integer.valueOf(this.uniId));
        }
        this.uniId = id;
        usedIds.add(id);
    }

    void setEmail(String email){

        if(email.indexOf('@') == -1){
            throw new IllegalArgumentException("An Email MUST include @provider");
        }
        this.email = email;
    }

    String getName(){

        return this.name;
    }

    int getId(){

        return this.uniId;
    }

    String getEmail(){

        return this.email;
    }
}
