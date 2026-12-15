package Model;

public class User {
    private int id;
    private String role;
    private String full_name;

    public User(int id,String role,String full_name){
        this.id = id;
        this.role = role;
        this.full_name = full_name;
    }

    public int getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }
}
