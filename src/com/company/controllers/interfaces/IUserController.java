package com.company.controllers.interfaces;

public interface IUserController {
    String createUser(String name, String surname, boolean gender);
    String getUser(int id);
    String getAllUsers();
    String getWeeklyAnalysis(int minutes);
    String calculateCalories(int type, int duration);
}