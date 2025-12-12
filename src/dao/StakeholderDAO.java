package dao;

import entity.Stakeholder;
import database.SystemDatabase;
import java.util.List;

public class StakeholderDAO implements Dao<Stakeholder> {


    private static int currentStakeholderId = 0;

    public StakeholderDAO() {

    }

    @Override
    public Stakeholder add(Stakeholder stakeholder) {

        stakeholder.setUserId(++currentStakeholderId);


        SystemDatabase.stakeholders.add(stakeholder);


        SystemDatabase.users.add(stakeholder);

        return stakeholder;
    }

    @Override
    public Stakeholder getById(int id) {

        for (Stakeholder stakeholder : SystemDatabase.stakeholders) {
            if (stakeholder.getUserId() == id) {
                return stakeholder;
            }
        }
        return null;
    }

    @Override
    public Stakeholder update(Stakeholder stakeholder) {

        for (int i = 0; i < SystemDatabase.stakeholders.size(); i++) {
            if (SystemDatabase.stakeholders.get(i).getUserId() == stakeholder.getUserId()) {

                SystemDatabase.stakeholders.set(i, stakeholder);
                return stakeholder;
            }
        }
        return null;
    }

    @Override
    public boolean delete(int id) {

        boolean removed = SystemDatabase.stakeholders.removeIf(sh -> sh.getUserId() == id);


        SystemDatabase.users.removeIf(user -> user.getUserId() == id && user instanceof Stakeholder);

        return removed;
    }

    public Stakeholder getByUsername(String username) {
        for (Stakeholder sh : SystemDatabase.stakeholders) {
            if (sh.getUsername().equalsIgnoreCase(username)) {
                return sh;
            }
        }
        return null;
    }


    public List<Stakeholder> getAll() {
        return SystemDatabase.stakeholders;
    }
}