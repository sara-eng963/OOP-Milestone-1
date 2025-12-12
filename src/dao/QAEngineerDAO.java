package dao;

import entity.QAEngineer;
import database.SystemDatabase;
import java.util.List;

public class QAEngineerDAO implements Dao<QAEngineer> {


    private static int currentQAEngineerId = 0;

    public QAEngineerDAO() {

    }

    @Override
    public QAEngineer add(QAEngineer qaEngineer) {

        qaEngineer.setUserId(++currentQAEngineerId);


        SystemDatabase.qaEngineers.add(qaEngineer);


        SystemDatabase.users.add(qaEngineer);

        return qaEngineer;
    }

    @Override
    public QAEngineer getById(int id) {

        for (QAEngineer qaEngineer : SystemDatabase.qaEngineers) {
            if (qaEngineer.getUserId() == id) {
                return qaEngineer;
            }
        }
        return null;
    }
    public QAEngineer getByUsername(String username) {

        for (QAEngineer qa : SystemDatabase.qaEngineers) {

            if (qa.getUsername().equalsIgnoreCase(username)) {
                return qa;
            }
        }
        return null;
    }

    @Override
    public QAEngineer update(QAEngineer qaEngineer) {

        for (int i = 0; i < SystemDatabase.qaEngineers.size(); i++) {
            if (SystemDatabase.qaEngineers.get(i).getUserId() == qaEngineer.getUserId()) {

                SystemDatabase.qaEngineers.set(i, qaEngineer);
                return qaEngineer;
            }
        }
        return null;
    }

    @Override
    public boolean delete(int id) {

        boolean removed = SystemDatabase.qaEngineers.removeIf(qa -> qa.getUserId() == id);


        SystemDatabase.users.removeIf(user -> user.getUserId() == id && user instanceof QAEngineer);

        return removed;
    }


    public List<QAEngineer> getAll() {
        return SystemDatabase.qaEngineers;
    }
}