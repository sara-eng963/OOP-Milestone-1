package entity;

import java.util.ArrayList;
import java.util.List;

public class Story extends WorkItem {


    private Epic epic;


    private List<Task> tasks = new ArrayList<>();


    public Story(int id, String title, String description,
                 String priority, User createdBy) {


        super(id, title, description, priority, createdBy);


        this.epic = null;
    }





    public List<Task> getTasks() {
        return tasks;
    }



    public void setEpic(Epic epic) {
        this.epic = epic;
    }
    public Epic getEpic() {
        return epic;
    }




    @Override
    public String getType() {
        return "Story";
    }
}