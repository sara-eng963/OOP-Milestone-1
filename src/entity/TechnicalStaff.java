package entity;

public abstract class TechnicalStaff extends User {

    private String teamName;


    public TechnicalStaff(int id, String username, String password, String teamName) {


        super(id, username, password);

        this.teamName = teamName;
    }


    public String getTeamName() {
        return teamName;
    }


}