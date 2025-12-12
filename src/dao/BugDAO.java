package dao;

import entity.Bug;
import entity.WorkItem;
import database.SystemDatabase;
import java.util.ArrayList;
import java.util.List;

public class BugDAO implements Dao<Bug> {

    private static int currentBugId = 0;

    public BugDAO() {

    }

    @Override
    public Bug add(Bug bug) {

        bug.setId(++currentBugId);


        SystemDatabase.bugs.add(bug);


        SystemDatabase.workItems.add(bug);

        return bug;
    }

    @Override
    public Bug getById(int id) {
        for (Bug bug : SystemDatabase.bugs) {
            if (bug.getId() == id) {
                return bug;
            }
        }
        return null;
    }

    @Override
    public Bug update(Bug bug) {
        Bug updatedBug = null;


        for (int i = 0; i < SystemDatabase.bugs.size(); i++) {
            if (SystemDatabase.bugs.get(i).getId() == bug.getId()) {
                SystemDatabase.bugs.set(i, bug);
                updatedBug = bug;
                break;
            }
        }


        if (updatedBug != null) {
            for (int i = 0; i < SystemDatabase.workItems.size(); i++) {

                if (SystemDatabase.workItems.get(i).getId() == bug.getId() &&
                        SystemDatabase.workItems.get(i) instanceof Bug) {
                    SystemDatabase.workItems.set(i, bug);
                    break;
                }
            }
        }

        return updatedBug;
    }

    @Override
    public boolean delete(int id) {

        boolean removedFromSpecific = SystemDatabase.bugs.removeIf(bug -> bug.getId() == id);



        SystemDatabase.workItems.removeIf(wi -> wi.getId() == id && wi instanceof Bug);

        return removedFromSpecific;
    }

    public List<Bug> getAll() {
        return SystemDatabase.bugs;
    }
}