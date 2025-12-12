package entity;

import java.util.ArrayList;
import java.util.List;

public class Epic extends WorkItem {


    private List<Story> stories = new ArrayList<>();


    public Epic(int id, String title, String description,
                String priority, User createdBy) {


        super(id, title, description, priority, createdBy);


    }




    public List<Story> getStories() {
        return stories;
    }




    @Override
    public String getType() {
        return "Epic";
    }
}