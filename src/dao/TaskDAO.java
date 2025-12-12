package dao;

import entity.Task;
import entity.WorkItem;
import database.SystemDatabase;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO implements Dao<Task> {

    private static int currentTaskId = 0;

    public TaskDAO() {

    }

    @Override
    public Task add(Task task) {

        task.setId(++currentTaskId);


        SystemDatabase.tasks.add(task);


        SystemDatabase.workItems.add(task);

        return task;
    }

    @Override
    public Task getById(int id) {
        for (Task task : SystemDatabase.tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public List<Task> getAll() {

        return SystemDatabase.tasks;
    }

    @Override
    public Task update(Task task) {
        Task updatedTask = null;


        for (int i = 0; i < SystemDatabase.tasks.size(); i++) {
            if (SystemDatabase.tasks.get(i).getId() == task.getId()) {
                SystemDatabase.tasks.set(i, task);
                updatedTask = task;
                break;
            }
        }


        if (updatedTask != null) {
            for (int i = 0; i < SystemDatabase.workItems.size(); i++) {

                if (SystemDatabase.workItems.get(i).getId() == task.getId() &&
                        SystemDatabase.workItems.get(i) instanceof Task) {
                    SystemDatabase.workItems.set(i, task);
                    break;
                }
            }
        }

        return updatedTask;
    }

    @Override
    public boolean delete(int id) {

        boolean removedFromSpecific = SystemDatabase.tasks.removeIf(task -> task.getId() == id);



        SystemDatabase.workItems.removeIf(wi -> wi.getId() == id && wi instanceof Task);

        return removedFromSpecific;
    }
}