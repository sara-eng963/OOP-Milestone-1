package entity;

public class ScrumMaster extends TechnicalStaff {

    public ScrumMaster(int id, String username, String password, String teamName) {

        super(id, username, password, teamName);
    }

    @Override
    public String getRole() {
        return "ScrumMaster";
    }
}