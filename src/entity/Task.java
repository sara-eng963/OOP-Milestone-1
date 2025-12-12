package entity;

public class Task extends WorkItem {


    private Story story;


    public Task(int id, String title, String description,
                String priority, User createdBy, Story story) {


        super(id, title, description, priority, createdBy);


        this.story = story;
    }


    public Story getStory() {
        return story;
    }


    public void setStory(Story story) {
        this.story = story;
    }

    @Override
    public String getType() {
        return "Task";
    }
}