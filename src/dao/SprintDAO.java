package dao;

import entity.Sprint;
import database.SystemDatabase;
import java.util.List;

public class SprintDAO implements Dao<Sprint> {
    private static int currentSprintId = 0;

    public SprintDAO() {

    }

    @Override
    public Sprint add(Sprint sprint) {

        sprint.setId(++currentSprintId);


        SystemDatabase.sprints.add(sprint);


        return sprint;
    }


    public List<Sprint> getAll() {

        return SystemDatabase.sprints;
    }

    @Override
    public Sprint getById(int id) {

        for (Sprint sprint : SystemDatabase.sprints) {
            if (sprint.getId() == id) {
                return sprint;
            }
        }
        return null;
    }

    @Override
    public boolean delete(int id) {


        return SystemDatabase.sprints.removeIf(sprint -> sprint.getId() == id);
    }

    @Override
    public Sprint update(Sprint sprint) {

        for (int i = 0; i < SystemDatabase.sprints.size(); i++) {
            if (SystemDatabase.sprints.get(i).getId() == sprint.getId()) {

                SystemDatabase.sprints.set(i, sprint);
                return sprint;
            }
        }
        return null;
    }
}