package dao;

import entity.Story;
import entity.WorkItem;
import database.SystemDatabase;
import java.util.ArrayList;
import java.util.List;

public class StoryDAO implements Dao<Story> {


    private static int currentStoryId = 0;

    public StoryDAO() {

    }

    @Override
    public Story add(Story story) {

        story.setId(++currentStoryId);


        SystemDatabase.stories.add(story);


        SystemDatabase.workItems.add(story);

        return story;
    }




    @Override
    public Story getById(int id) {

        for (Story story : SystemDatabase.stories) {
            if (story.getId() == id) {
                return story;
            }
        }
        return null;
    }

    @Override
    public Story update(Story story) {

        for (int i = 0; i < SystemDatabase.stories.size(); i++) {
            if (SystemDatabase.stories.get(i).getId() == story.getId()) {
                SystemDatabase.stories.set(i, story);
                return story;
            }
        }
        return null;
    }

    @Override
    public boolean delete(int id) {

        return SystemDatabase.stories.removeIf(story -> story.getId() == id);
    }


    public List<Story> getAll() {
        return SystemDatabase.stories;
    }
}