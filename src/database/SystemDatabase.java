package database;

import java.util.ArrayList;
import java.util.List;

import entity.*;

public class SystemDatabase {


    public static List<User> users = new ArrayList<>();
    public static List<WorkItem> workItems = new ArrayList<>();
    public static List<Sprint> sprints = new ArrayList<>();


    public static List<Developer> developers = new ArrayList<>();
    public static List<QAEngineer> qaEngineers = new ArrayList<>();
    public static List<ScrumMaster> scrumMasters = new ArrayList<>();
    public static List<Stakeholder> stakeholders = new ArrayList<>();


    public static List<Epic> epics = new ArrayList<>();
    public static List<Story> stories = new ArrayList<>();
    public static List<Bug> bugs = new ArrayList<>();
    public static List<Task> tasks = new ArrayList<>();


}