package entity;

public class Developer extends TechnicalStaff {

    public Developer(int id, String username, String password, String teamName) {

        super(id, username, password, teamName);
    }

    @Override
    public String getRole() {
        return "Developer";
    }
}