package com.company.controllers;

import com.company.models.User;
import com.company.controllers.interfaces.IUserController;
import com.company.repositories.interfaces.IUserRepository;

import java.util.List;

public class UserController implements IUserController {
    private final IUserRepository repo;

    public UserController(IUserRepository repo) {
        this.repo = repo;
    }

    @Override
    public String createUser(String name, String surname, boolean gender) {
        User user = new User(name, surname, gender);
        boolean created = repo.createUser(user);
        return (created ? "User was created!" : "User creation failed!");
    }

    @Override
    public String getUser(int id) {
        User user = repo.getUser(id);
        return (user == null ? "User was not found!" : user.toString());
    }

    @Override
    public String getAllUsers() {
        List<User> users = repo.getAllUsers();
        StringBuilder response = new StringBuilder();
        if (users.isEmpty()) return "No users found.";

        for (User user : users) {
            response.append(user.toString()).append("\n");
        }
        return response.toString();
    }

    @Override
    public String getWeeklyAnalysis(int totalMinutes) {
        String result = "--- WEEKLY ACTIVITY ANALYSIS ---\n";
        result += "Total workout time: " + totalMinutes + " min.\n";

        if (totalMinutes >= 150) {
            result += "Status: WHO norm completed! Excellent job.";
        } else {
            int missing = 150 - totalMinutes;
            result += "Status: Low activity. You need " + missing + " more minutes this week.";
        }
        return result;
    }

    @Override
    public String calculateCalories(int type, int duration) {
        String activityName;
        double coeff;

        switch (type) {
            case 1: activityName = "Running"; coeff = 10.5; break;
            case 2: activityName = "Swimming"; coeff = 8.0; break;
            case 3: activityName = "Gym"; coeff = 5.5; break;
            default: return "Invalid activity type selected.";
        }

        double burned = duration * coeff;
        return "Activity: " + activityName + "\n" +
                "Duration: " + duration + " min\n" +
                "Estimated calories burned: " + burned + " kcal";
    }
}