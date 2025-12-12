package dao;

import entity.Developer;
import database.SystemDatabase;
import entity.User;
import java.util.List;
import java.util.ArrayList;

public class DeveloperDAO implements Dao<Developer> {


    private static int currentDeveloperId = 0;

    public DeveloperDAO(){

    }

    @Override
    public Developer add(Developer developer) {

        developer.setUserId(++currentDeveloperId);


        SystemDatabase.developers.add(developer);


        SystemDatabase.users.add(developer);

        return developer;
    }

    @Override
    public Developer getById(int id) {

        for (Developer developer : SystemDatabase.developers) {
            if (developer.getUserId() == id) {
                return developer;
            }
        }
        return null;
    }

    public Developer getByUsername(String username) {

        for (Developer dev : SystemDatabase.developers) {

            if (dev.getUsername().equalsIgnoreCase(username)) {
                return dev;
            }
        }
        return null;
    }

    @Override
    public Developer update(Developer developer) {

        for (int i = 0; i < SystemDatabase.developers.size(); i++) {
            if (SystemDatabase.developers.get(i).getUserId() == developer.getUserId()) {

                SystemDatabase.developers.set(i, developer);
                return developer;
            }
        }
        return null;
    }

    @Override
    public boolean delete(int id) {


        return SystemDatabase.developers.removeIf(developer -> developer.getUserId() == id);
    }


    public List<Developer> getAll() {
        return SystemDatabase.developers;
    }
}