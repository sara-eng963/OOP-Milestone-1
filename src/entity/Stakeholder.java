package entity;

public class Stakeholder extends User {


    public Stakeholder(int id, String username, String password) {


        super(id, username, password);
    }

    @Override
    public String getRole() {
        return "Stakeholder";
    }
}