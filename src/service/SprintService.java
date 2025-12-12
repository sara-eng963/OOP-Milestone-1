package service;

import entity.Sprint;
import entity.User;
import entity.ScrumMaster;
import entity.WorkItem;
import java.util.Date;
import java.util.List;

import dao.SprintDAO;

public class SprintService {

    private SprintDAO sprintDAO = new SprintDAO();


    private boolean validateDates(Date startDate, Date endDate) {
        return startDate.before(endDate);
    }

    public Sprint createSprint(String objective, Date startDate, Date endDate, User actingUser) {


        if (!(actingUser instanceof ScrumMaster)) {
            System.out.println("Sprint Creation FAILED: Only a Scrum Master can create a sprint.");
            return null;
        }


        if (!validateDates(startDate, endDate)) {
            System.out.println("Sprint Creation FAILED: End date must be after start date.");
            return null;
        }


        Sprint newSprint = new Sprint(0, objective, startDate, endDate);


        Sprint savedSprint = sprintDAO.add(newSprint);

        System.out.println("SUCCESS! Sprint '" + savedSprint.getObjective() + "' created by " + actingUser.getUsername());
        return savedSprint;
    }

    public boolean assignTeam(Sprint sprint, List<User> team, User actingUser) {


        if (!(actingUser instanceof ScrumMaster)) {
            System.out.println("Assignment FAILED: Only a Scrum Master can assign a team to a sprint.");
            return false;
        }


        sprint.getAssignedTeam().addAll(team);



        System.out.println("SUCCESS! " + team.size() + " members assigned to Sprint '" + sprint.getObjective() + "'.");
        return true;
    }

    public boolean addWork(Sprint sprint, List<WorkItem> workItems, User actingUser) {


        if (!(actingUser instanceof ScrumMaster)) {
            System.out.println("Adding Work FAILED: Only a Scrum Master can add work items to a sprint.");
            return false;
        }


        sprint.getAssignedWork().addAll(workItems);



        System.out.println("SUCCESS! " + workItems.size() + " work items added to Sprint '" + sprint.getObjective() + "'.");
        return true;
    }
}