package entity;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Sprint {

    private int id;
    private String objective;
    private Date startDate;
    private Date endDate;


    private List<User> assignedTeam;
    private List<WorkItem> assignedWork;


    public Sprint(int id, String objective, Date startDate, Date endDate) {
        this.id = id;
        this.objective = objective;
        this.startDate = startDate;
        this.endDate = endDate;


        this.assignedTeam = new ArrayList<>();
        this.assignedWork = new ArrayList<>();
    }





    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }

    public String getObjective() {
        return objective;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }


    public List<User> getAssignedTeam() {
        return assignedTeam;
    }


    public List<WorkItem> getAssignedWork() {
        return assignedWork;
    }


}