package service;

import entity.User;
import entity.Stakeholder;
import entity.Epic;
import entity.Story;
import entity.Task;
import entity.ScrumMaster;
import java.util.List;
import java.util.ArrayList;
import entity.WorkItem;

import dao.EpicDAO;
import dao.StoryDAO;

public class WorkItemService {

    private EpicDAO epicDAO = new EpicDAO();
    private StoryDAO storyDAO = new StoryDAO();








    public Epic getEpicById(int id, User actingUser) {
        Epic epic = epicDAO.getById(id);
        if (epic != null) {
            System.out.println("View SUCCESS! Retrieved Epic ID: " + epic.getId() + ", Title: " + epic.getTitle());
        } else {
            System.out.println("View FAILED: Epic ID " + id + " not found.");
        }
        return epic;
    }


    public Story getStoryById(int id, User actingUser) {
        Story story = storyDAO.getById(id);
        if (story != null) {
            System.out.println("View SUCCESS! Retrieved Story ID: " + story.getId() + ", Title: " + story.getTitle());
        } else {
            System.out.println("View FAILED: Story ID " + id + " not found.");
        }
        return story;
    }


    public List<Epic> getAllEpics(User actingUser) {
        List<Epic> epics = epicDAO.getAll();
        if (epics.isEmpty()) {
            System.out.println("View SUCCESS: No Epics currently available.");
        } else {
            System.out.println("View SUCCESS: Retrieved " + epics.size() + " Epics for user " + actingUser.getUsername() + ".");

            for (Epic epic : epics) {
                System.out.println("   - Epic ID " + epic.getId() + ": " + epic.getTitle());
            }
        }
        return epics;
    }


    public List<Story> getAllStories(User actingUser) {
        List<Story> stories = storyDAO.getAll();
        if (stories.isEmpty()) {
            System.out.println("View SUCCESS: No Stories currently available.");
        } else {
            System.out.println("View SUCCESS: Retrieved " + stories.size() + " Stories for user " + actingUser.getUsername() + ".");

            for (Story story : stories) {
                System.out.println("   - Story ID " + story.getId() + ": " + story.getTitle());
            }
        }
        return stories;
    }






    public Epic createEpic(String title, String description, String priority, User actingUser) {

        if (!(actingUser instanceof ScrumMaster) && !(actingUser instanceof Stakeholder)) {
            System.out.println("Creation FAILED: User " + actingUser.getUsername() +
                    " does not have authority to create high-level Epics.");
            return null;
        }


        Epic newEpic = new Epic(0, title, description, priority, actingUser);
        Epic savedEpic = epicDAO.add(newEpic);

        if (savedEpic != null) {
            System.out.println("SUCCESS! Epic " + savedEpic.getTitle() + " created by " + savedEpic.getCreatedBy().getUsername() + ".");
        }
        return savedEpic;
    }

    public Story createStory(String title, String description, String priority, User actingUser) {

        if (!(actingUser instanceof ScrumMaster) && !(actingUser instanceof Stakeholder)) {
            System.out.println("Creation FAILED: User " + actingUser.getUsername() +
                    " does not have authority to create high-level Stories.");
            return null;
        }


        Story newStory = new Story(0, title, description, priority, actingUser);
        Story savedStory = storyDAO.add(newStory);

        if (savedStory != null) {
            System.out.println("SUCCESS! Story " + savedStory.getTitle() + " created by " + savedStory.getCreatedBy().getUsername() + ".");
        }
        return savedStory;
    }





    public boolean linkStoryToEpic(Epic epic, Story story, User actingUser) {


        if (!(actingUser instanceof ScrumMaster) && !(actingUser instanceof Stakeholder)) {
            System.out.println("Linking FAILED: User " + actingUser.getUsername() +
                    " is not authorized to link high-level items. Only SM or Stakeholder can link Stories to Epics.");
            return false;
        }


        if (epic == null || story == null) {
            System.out.println("Linking FAILED: Epic or Story object is null.");
            return false;
        }


        epic.getStories().add(story);
        story.setEpic(epic);

        System.out.println("SUCCESS! Story '" + story.getTitle() + "' linked to Epic '" + epic.getTitle() + "' by " + actingUser.getUsername() + ".");
        return true;
    }

    public boolean linkTaskToStory(Story story, Task task, User actingUser) {


        if (!(actingUser instanceof ScrumMaster)) {
            System.out.println("Linking FAILED: User " + actingUser.getUsername() +
                    " is not authorized to structure the backlog. Only Scrum Master can link Tasks to Stories.");
            return false;
        }


        if (story == null || task == null) {
            System.out.println("Linking FAILED: Story or Task object is null.");
            return false;
        }


        story.getTasks().add(task);
        task.setStory(story);

        System.out.println("SUCCESS! Task '" + task.getTitle() + "' linked to Story '" + story.getTitle() + "' by " + actingUser.getUsername() + ".");
        return true;
    }

    public Epic updateEpic(Epic epic, User actingUser, String newStatus) {


        if (!(actingUser instanceof ScrumMaster) &&
                (epic.getCreatedBy() == null || !epic.getCreatedBy().getUsername().equals(actingUser.getUsername()))) {

            System.out.println("Modification FAILED: User " + actingUser.getUsername() +
                    " is not authorized to update Epic ID " + epic.getId() + ".");
            return null;
        }





        if (newStatus != null && !newStatus.isEmpty()) {
            epic.setStatus(newStatus);
            System.out.println("Status of Epic ID " + epic.getId() + " changed to: " + newStatus);
        }


        Epic updatedEpic = epicDAO.update(epic);

        if (updatedEpic != null) {
            System.out.println("Update SUCCESS! Epic ID " + updatedEpic.getId() + " updated by " + actingUser.getUsername() + ".");
        }
        return updatedEpic;
    }

    public Story updateStory(Story story, User actingUser, String newStatus) {


        if (!(actingUser instanceof ScrumMaster) &&
                (story.getCreatedBy() == null || !story.getCreatedBy().getUsername().equals(actingUser.getUsername()))) {

            System.out.println("Modification FAILED: User " + actingUser.getUsername() +
                    " is not authorized to update Story ID " + story.getId() + ".");
            return null;
        }





        if (newStatus != null && !newStatus.isEmpty()) {
            story.setStatus(newStatus);
            System.out.println("Status of Story ID " + story.getId() + " changed to: " + newStatus);
        }


        Story updatedStory = storyDAO.update(story);

        if (updatedStory != null) {
            System.out.println("Update SUCCESS! Story ID " + updatedStory.getId() + " updated by " + actingUser.getUsername() + ".");
        }
        return updatedStory;
    }

    public boolean deleteEpic(int id, User actingUser) {
        Epic epicToDelete = epicDAO.getById(id);
        if (epicToDelete == null) {
            System.out.println("Delete FAILED: Epic ID " + id + " not found.");
            return false;
        }


        if (!(actingUser instanceof ScrumMaster) &&
                (epicToDelete.getCreatedBy() == null || !epicToDelete.getCreatedBy().getUsername().equals(actingUser.getUsername()))) {

            System.out.println("Delete FAILED: User " + actingUser.getUsername() +
                    " is not authorized to delete Epic ID " + id + ".");
            return false;
        }


        boolean deleted = epicDAO.delete(id);
        if (deleted) {
            System.out.println("Delete SUCCESS! Epic ID " + id + " deleted by " + actingUser.getUsername() + ".");
        } else {
            System.out.println("Delete FAILED: Error during DAO deletion for Epic ID " + id + ".");
        }
        return deleted;
    }

    public boolean deleteStory(int id, User actingUser) {
        Story storyToDelete = storyDAO.getById(id);
        if (storyToDelete == null) {
            System.out.println("Delete FAILED: Story ID " + id + " not found.");
            return false;
        }


        if (!(actingUser instanceof ScrumMaster) &&
                (storyToDelete.getCreatedBy() == null || !storyToDelete.getCreatedBy().getUsername().equals(actingUser.getUsername()))) {

            System.out.println("Delete FAILED: User " + actingUser.getUsername() +
                    " is not authorized to delete Story ID " + id + ".");
            return false;
        }


        boolean deleted = storyDAO.delete(id);
        if (deleted) {
            System.out.println("Delete SUCCESS! Story ID " + id + " deleted by " + actingUser.getUsername() + ".");
        } else {
            System.out.println("Delete FAILED: Error during DAO deletion for Story ID " + id + ".");
        }
        return deleted;
    }
}