package entity;

public abstract class WorkItem {

    private int id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private User createdBy;
    private TechnicalStaff assignedTo;

    public WorkItem(int id, String title, String description,
                    String priority, User createdBy) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = "To Do";
        this.createdBy = createdBy;
    }


    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }

    public TechnicalStaff getAssignedTo() {
        return assignedTo;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setAssignedTo(TechnicalStaff staff) {
        this.assignedTo = staff;
    }
    public String getStatus() {
        return status;
    }
    public User getCreatedBy() {
        return createdBy;
    }

    public void setStatus(String newStatus) {
        this.status = newStatus;
    }

    public abstract String getType();
    public String getDescription() {
        return description;
    }
    public String getPriority() {
        return priority;
    }
}