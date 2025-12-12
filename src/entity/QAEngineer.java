package entity;

public class QAEngineer extends TechnicalStaff {

    public QAEngineer(int id, String username, String password, String teamName) {

        super(id, username, password, teamName);
    }

    @Override
    public String getRole() {
        return "QAEngineer";
    }
}