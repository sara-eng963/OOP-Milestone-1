package service;

import entity.User;
import entity.Developer;
import entity.ScrumMaster;
import entity.Stakeholder;
import entity.QAEngineer;
import dao.DeveloperDAO;
import dao.ScrumMasterDAO;
import dao.QAEngineerDAO;
import dao.StakeholderDAO;

public class UserService {

    private DeveloperDAO developerDAO = new DeveloperDAO();
    private ScrumMasterDAO scrumMasterDAO = new ScrumMasterDAO();
    private QAEngineerDAO qaEngineerDAO = new QAEngineerDAO();
    private StakeholderDAO stakeholderDAO = new StakeholderDAO();

    public boolean registerUser(String username, String password, String role) {

        User newUser = null;
        String teamNamePlaceholder = "Default Team";
        User savedUser = null;


        switch (role.toUpperCase()) {
            case "DEVELOPER":
                newUser = new Developer(0, username, password, teamNamePlaceholder);

                savedUser = developerDAO.add((Developer)newUser);
                break;
            case "SCRUMMASTER":
                newUser = new ScrumMaster(0, username, password, teamNamePlaceholder);
                savedUser = scrumMasterDAO.add((ScrumMaster)newUser);
                break;
            case "QAENGINEER":
                newUser = new QAEngineer(0, username, password, teamNamePlaceholder);
                savedUser = qaEngineerDAO.add((QAEngineer)newUser);
                break;
            case "STAKEHOLDER":
                newUser = new Stakeholder(0, username, password);
                savedUser = stakeholderDAO.add((Stakeholder)newUser);
                break;
            default:
                System.out.println("Registration FAILED: Invalid role specified.");
                return false;
        }


        if (savedUser != null) {
            System.out.println("SUCCESS! User " + savedUser.getUsername() + " (ID:" + savedUser.getUserId() +
                    ") registered successfully as " + savedUser.getRole() + ".");
            return true;
        }
        return false;
    }


    public User login(String username, String password) {

        User retrievedUser = null;

        if (retrievedUser == null) {
            retrievedUser = stakeholderDAO.getByUsername(username);
        }

        if (retrievedUser == null) {
            retrievedUser = developerDAO.getByUsername(username);
        }

        if (retrievedUser == null) {
            retrievedUser = scrumMasterDAO.getByUsername(username);
        }

        if (retrievedUser == null) {
            retrievedUser = qaEngineerDAO.getByUsername(username);
        }


        if (retrievedUser == null) {
            System.out.println("Login FAILED: Username not found.");
            return null;
        }


        if (retrievedUser.getPassword().equals(password)) {
            System.out.println("Login SUCCESS! Returning " + retrievedUser.getRole() + " object.");
            return retrievedUser;
        } else {
            System.out.println("Login FAILED: Invalid password.");
            return null;
        }
    }
}