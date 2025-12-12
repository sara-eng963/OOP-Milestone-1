package entity;

public class Bug extends WorkItem {


    private String severity;


    public Bug(int id, String title, String description,
               String priority, User createdBy,
               String severity) {


        super(id, title, description, priority, createdBy);


        this.severity = severity;
    }



    public String getSeverity() {
        return severity;
    }

    @Override
    public String getType() {
        return "Bug";
    }
}