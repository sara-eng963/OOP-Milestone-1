package service;

import entity.Task;
import entity.Developer;
import entity.User;
import entity.ScrumMaster;
import entity.Stakeholder;
import entity.QAEngineer;
import entity.Bug;
import entity.TechnicalStaff;
import entity.Story;
import java.util.List;
import java.util.ArrayList;

import dao.TaskDAO;
import dao.BugDAO;

public class TaskService {

    private TaskDAO taskDAO = new TaskDAO();
    private BugDAO bugDAO = new BugDAO();







    public Task getTaskById(int id, User actingUser) {
        if (actingUser instanceof Stakeholder) {
            System.out.println("View Restriction FAILED: Stakeholder is not authorized to view Task ID " + id);
            return null;
        }
        Task task = taskDAO.getById(id);
        if (task != null) {

            String assignedUser = (task.getAssignedTo() != null) ? task.getAssignedTo().getUsername() : "Unassigned";

            System.out.println("View SUCCESS! Task ID: " + task.getId() +
                    ", Title: " + task.getTitle() +
                    ", Status: " + task.getStatus() +
                    ", Assigned To: " + assignedUser +
                    " viewed by " + actingUser.getUsername() + ".");
        } else {
            System.out.println("View FAILED: Task ID " + id + " not found.");
        }
        return task;
    }

    public Bug getBugById(int id, User actingUser) {
        if (actingUser instanceof Stakeholder) {
            System.out.println("View Restriction FAILED: Stakeholder is not authorized to view Bug ID " + id);
            return null;
        }
        Bug bug = bugDAO.getById(id);
        if (bug != null) {

            String assignedUser = (bug.getAssignedTo() != null) ? bug.getAssignedTo().getUsername() : "Unassigned";

            System.out.println("View SUCCESS! Bug ID: " + bug.getId() +
                    ", Title: " + bug.getTitle() +
                    ", Status: " + bug.getStatus() +
                    ", Severity: " + bug.getSeverity() +
                    ", Assigned To: " + assignedUser +
                    " viewed by " + actingUser.getUsername() + ".");
        } else {
            System.out.println("View FAILED: Bug ID " + id + " not found.");
        }
        return bug;
    }


    public List<Task> getAllTasksForUser(User actingUser) {
        if (actingUser instanceof Stakeholder) {
            System.out.println("View Restriction FAILED: Stakeholder is not authorized to view low-level Tasks.");
            return new ArrayList<>();
        }
        List<Task> tasks = taskDAO.getAll();

        if (tasks.isEmpty()) {
            System.out.println("View SUCCESS: No Tasks currently available.");
        } else {
            System.out.println("View SUCCESS! Retrieved " + tasks.size() + " Tasks for user " + actingUser.getUsername() + ":");

            for (Task task : tasks) {
                String assignedUser = (task.getAssignedTo() != null) ? task.getAssignedTo().getUsername() : "Unassigned";

                System.out.println("   - ID: " + task.getId() +
                        ", Title: " + task.getTitle() +
                        ", Status: " + task.getStatus() +
                        ", Assigned To: " + assignedUser);
            }
        }
        return tasks;
    }


    public List<Bug> getAllBugsForUser(User actingUser) {
        if (actingUser instanceof Stakeholder) {
            System.out.println("View Restriction FAILED: Stakeholder is not authorized to view low-level Bugs.");
            return new ArrayList<>();
        }
        List<Bug> bugs = bugDAO.getAll();

        if (bugs.isEmpty()) {
            System.out.println("View SUCCESS: No Bugs currently available.");
        } else {
            System.out.println("View SUCCESS! Retrieved " + bugs.size() + " Bugs for user " + actingUser.getUsername() + ":");

            for (Bug bug : bugs) {
                String assignedUser = (bug.getAssignedTo() != null) ? bug.getAssignedTo().getUsername() : "Unassigned";

                System.out.println("   - ID: " + bug.getId() +
                        ", Title: " + bug.getTitle() +
                        ", Status: " + bug.getStatus() +
                        ", Severity: " + bug.getSeverity() +
                        ", Assigned To: " + assignedUser);
            }
        }
        return bugs;
    }




    public boolean assignTask(Task task, User actingUser, TechnicalStaff assignee) {
        if (!(actingUser instanceof ScrumMaster)) {
            System.out.println("Assignment FAILED! User " + actingUser.getUsername() + " does not have permission. Only ScrumMaster can assign tasks.");
            return false;
        }
        if (task.getAssignedTo() != null) {
            System.out.println("Warning: Task " + task.getTitle() + " was reassigned...");
        }

        task.setAssignedTo(assignee);
        System.out.println("SUCCESS! Task " + task.getTitle() + " assigned to " + assignee.getUsername() + ".");
        return true;
    }


    public boolean assignBug(Bug bug, User actingUser, TechnicalStaff assignee) {
        if (!(actingUser instanceof ScrumMaster)) {
            System.out.println("Assignment FAILED! User " + actingUser.getUsername() + " does not have permission. Only ScrumMaster can assign bugs.");
            return false;
        }
        if (bug.getAssignedTo() != null) {
            System.out.println("Warning: Bug " + bug.getTitle() + " was reassigned...");
        }
        bug.setAssignedTo(assignee);
        System.out.println("SUCCESS! Bug " + bug.getTitle() + " assigned to " + assignee.getUsername() + ".");
        return true;
    }

    public Task createTask(String title, String description, String priority, User actingUser) {


        if (actingUser instanceof Stakeholder) {
            System.out.println("Creation FAILED: Stakeholder " + actingUser.getUsername() + " cannot create low-level Tasks.");
            return null;
        }


        Task newTask = new Task(0, title, description, priority, actingUser, null);
        Task savedTask = taskDAO.add(newTask);

        if (savedTask != null) {
            System.out.println("SUCCESS! Task " + savedTask.getTitle() + " created by " + actingUser.getUsername() + ".");
        }
        return savedTask;
    }

    public Bug createBug(String title, String description, String priority, String severity, User actingUser) {


        if (!(actingUser instanceof QAEngineer) && !(actingUser instanceof ScrumMaster)) {
            System.out.println("Creation FAILED: User " + actingUser.getUsername() + " does not have authority. Only QA Engineer or Scrum Master can create Bugs.");
            return null;
        }


        Bug newBug = new Bug(0, title, description, priority, actingUser, severity);
        Bug savedBug = bugDAO.add(newBug);

        if (savedBug != null) {
            System.out.println("SUCCESS! Bug " + savedBug.getTitle() + " created by " + actingUser.getUsername() + ".");
        }
        return savedBug;
    }

    public Task updateTask(Task task, User actingUser, String newStatus) {

        if (actingUser instanceof Stakeholder) {
            System.out.println("Update Restriction: Stakeholder is not authorized to update Task ID " + task.getId());
            return null;
        }


        if (actingUser instanceof ScrumMaster) {
            task.setStatus(newStatus);
            System.out.println("Status Update SUCCESS (Override by ScrumMaster: " + actingUser.getUsername() + ").");
            return taskDAO.update(task);
        }


        if (actingUser instanceof Developer) {

            boolean isAssignedToUser = task.getAssignedTo() != null && task.getAssignedTo().getUserId() == actingUser.getUserId();

            if (isAssignedToUser) {

                if (newStatus.equals("To Do") || newStatus.equals("In Progress") || newStatus.equals("Ready for Test")) {
                    task.setStatus(newStatus);
                    System.out.println("Status Update SUCCESS by Developer " + actingUser.getUsername() + ". New Status: " + newStatus);
                    return taskDAO.update(task);
                } else {

                    System.out.println("Status Update FAILED! Developer is restricted to To Do/In Progress/Ready for Test.");
                    return null;
                }
            } else {

                System.out.println("Status Update FAILED! Developer can only update tasks assigned to them.");
                return null;
            }
        }


        if (actingUser instanceof QAEngineer) {
            if (newStatus.equals("Testing") || newStatus.equals("Failed Test") || newStatus.equals("Passed Test")) {
                task.setStatus(newStatus);
                System.out.println("Status Update SUCCESS by QA Engineer. New Status: " + newStatus);
                return taskDAO.update(task);
            }
            System.out.println("Status Update FAILED. QA Engineer is restricted to test-related statuses.");
            return null;
        }

        System.out.println("Status Update FAILED. User role not authorized for any task update.");
        return null;
    }

    public Bug updateBug(Bug bug, User actingUser, String newStatus) {

        if (actingUser instanceof Stakeholder) {
            System.out.println("Update Restriction: Stakeholder is not authorized to update Bug ID " + bug.getId());
            return null;
        }


        if (actingUser instanceof ScrumMaster) {
            bug.setStatus(newStatus);
            System.out.println("Bug Status Update SUCCESS (Override by ScrumMaster: " + actingUser.getUsername() + ").");
            return bugDAO.update(bug);
        }


        if (actingUser instanceof Developer) {

            boolean isAssignedToUser = bug.getAssignedTo() != null && bug.getAssignedTo().getUserId() == actingUser.getUserId();

            if (isAssignedToUser) {

                if (newStatus.equals("To Do") || newStatus.equals("In Progress") || newStatus.equals("Ready for Test")) {
                    bug.setStatus(newStatus);
                    System.out.println("Bug Status Update SUCCESS by Developer " + actingUser.getUsername() + ". New Status: " + newStatus);
                    return bugDAO.update(bug);
                } else {

                    System.out.println("Bug Status Update FAILED! Developer is restricted to To Do/In Progress/Ready for Test.");
                    return null;
                }
            } else {

                System.out.println("Bug Status Update FAILED! Developer can only update bugs assigned to them.");
                return null;
            }
        }


        if (actingUser instanceof QAEngineer) {
            if (newStatus.equals("Testing") || newStatus.equals("Failed Test") || newStatus.equals("Passed Test")) {
                bug.setStatus(newStatus);
                System.out.println("Bug Status Update SUCCESS by QA Engineer. New Status: " + newStatus);
                return bugDAO.update(bug);
            }
            System.out.println("Bug Status Update FAILED. QA Engineer is restricted to test-related statuses.");
            return null;
        }

        System.out.println("Bug Status Update FAILED. User role not authorized for any bug update.");
        return null;
    }


    public boolean deleteTask(int id, User actingUser) {


        Task taskToDelete = taskDAO.getById(id);
        if (taskToDelete == null) {
            System.out.println("Delete FAILED: Task ID " + id + " not found.");
            return false;
        }



        boolean isAuthorized = (actingUser instanceof ScrumMaster) ||
                (taskToDelete.getCreatedBy() != null &&
                        taskToDelete.getCreatedBy().getUsername().equals(actingUser.getUsername()));

        if (!isAuthorized) {
            System.out.println("Delete FAILED: User " + actingUser.getUsername() +
                    " is not authorized to delete Task ID " + id + ". Only SM or Creator can delete.");
            return false;
        }


        boolean deleted = taskDAO.delete(id);
        if (deleted) {
            System.out.println("Delete SUCCESS: Task ID " + id + " deleted by " + actingUser.getUsername() + ".");
        } else {
            System.out.println("Delete FAILED: Error during DAO deletion for Task ID " + id + ".");
        }
        return deleted;
    }

    public boolean deleteBug(int id, User actingUser) {


        Bug bugToDelete = bugDAO.getById(id);
        if (bugToDelete == null) {
            System.out.println("Delete FAILED: Bug ID " + id + " not found.");
            return false;
        }



        boolean isAuthorized = (actingUser instanceof ScrumMaster) ||
                (actingUser instanceof QAEngineer) ||
                (bugToDelete.getCreatedBy() != null &&
                        bugToDelete.getCreatedBy().getUsername().equals(actingUser.getUsername()));

        if (!isAuthorized) {
            System.out.println("Delete FAILED: User " + actingUser.getUsername() +
                    " is not authorized to delete Bug ID " + id + ". Only SM, Creator, or QA Engineer can delete.");
            return false;
        }


        boolean deleted = bugDAO.delete(id);
        if (deleted) {
            System.out.println("Delete SUCCESS: Bug ID " + id + " deleted by " + actingUser.getUsername() + ".");
        } else {
            System.out.println("Delete FAILED: Error during DAO deletion for Bug ID " + id + ".");
        }
        return deleted;
    }
}