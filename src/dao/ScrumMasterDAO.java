package dao;

import entity.ScrumMaster;
import entity.User;
import database.SystemDatabase;
import java.util.List;

public class ScrumMasterDAO implements Dao<ScrumMaster> {


    private static int currentScrumMasterId = 0;

    public ScrumMasterDAO() {

    }

    @Override
    public ScrumMaster add(ScrumMaster scrumMaster) {

        scrumMaster.setUserId(++currentScrumMasterId);


        SystemDatabase.scrumMasters.add(scrumMaster);


        SystemDatabase.users.add(scrumMaster);

        return scrumMaster;
    }

    @Override
    public ScrumMaster getById(int id) {

        for (ScrumMaster scrumMaster : SystemDatabase.scrumMasters) {
            if (scrumMaster.getUserId() == id) {
                return scrumMaster;
            }
        }
        return null;
    }
    public ScrumMaster getByUsername(String username) {

        for (ScrumMaster sm : SystemDatabase.scrumMasters) {

            if (sm.getUsername().equalsIgnoreCase(username)) {
                return sm;
            }
        }
        return null;
    }

    @Override
    public ScrumMaster update(ScrumMaster scrumMaster) {

        for (int i = 0; i < SystemDatabase.scrumMasters.size(); i++) {
            if (SystemDatabase.scrumMasters.get(i).getUserId() == scrumMaster.getUserId()) {

                SystemDatabase.scrumMasters.set(i, scrumMaster);
                return scrumMaster;
            }
        }
        return null;
    }

    @Override
    public boolean delete(int id) {

        boolean removed = SystemDatabase.scrumMasters.removeIf(sm -> sm.getUserId() == id);


        SystemDatabase.users.removeIf(user -> user.getUserId() == id && user instanceof ScrumMaster);

        return removed;
    }


    public List<ScrumMaster> getAll() {
        return SystemDatabase.scrumMasters;
    }
}