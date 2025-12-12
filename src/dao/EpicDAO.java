package dao;

import entity.Epic;
import entity.WorkItem;
import database.SystemDatabase;
import java.util.ArrayList;
import java.util.List;

public class EpicDAO implements Dao<Epic> {


    private static int currentEpicId = 0;

    public EpicDAO(){

    }

    @Override
    public Epic add(Epic epic) {

        epic.setId(++currentEpicId);


        SystemDatabase.epics.add(epic);


        SystemDatabase.workItems.add(epic);

        return epic;
    }


    @Override
    public Epic getById(int id) {
        for (Epic epic : SystemDatabase.epics) {
            if (epic.getId() == id) {
                return epic;
            }
        }
        return null;
    }

    @Override
    public Epic update(Epic epic) {

        for (int i = 0; i < SystemDatabase.epics.size(); i++) {
            if (SystemDatabase.epics.get(i).getId() == epic.getId()) {

                SystemDatabase.epics.set(i, epic);
                return epic;
            }
        }
        return null;
    }

    @Override
    public boolean delete(int id) {

        return SystemDatabase.epics.removeIf(epic -> epic.getId() == id);
    }


    public List<Epic> getAll() {
        return SystemDatabase.epics;
    }

}