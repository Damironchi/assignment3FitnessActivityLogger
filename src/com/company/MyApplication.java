package com.company;

import com.company.controllers.interfaces.IUserController;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MyApplication {
    private final Scanner scanner = new Scanner(System.in);
    private final IUserController controller;

    public MyApplication(IUserController controller) {
        this.controller = controller;
    }

    private void mainMenu() {
        System.out.println();
        System.out.println("Welcome to Fitness Activity Logger");
        System.out.println("Select option:");
        System.out.println("1. Get all users");
        System.out.println("2. Get user by id");
        System.out.println("3. Create user");
        System.out.println("4. Weekly activity analysis (Business Logic)");
        System.out.println("5. Calculate calories burned (New!)");
        System.out.println("0. Exit");
        System.out.println();
        System.out.print("Enter option (0-5): ");
    }

    public void start() {
        while (true) {
            mainMenu();
            try {
                int option = scanner.nextInt();

                if (option == 0) break;

                switch (option) {
                    case 1: getAllUsersMenu(); break;
                    case 2: getUserByIdMenu(); break;
                    case 3: createUserMenu(); break;
                    case 4: weeklyAnalysisMenu(); break;
                    case 5: calculateCaloriesMenu(); break;
                    default: System.out.println("Invalid option!"); break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Input must be integer: " + e);
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println("*************************");
        }
    }

    public void getAllUsersMenu() {
        String response = controller.getAllUsers();
        System.out.println(response);
    }

    public void getUserByIdMenu() {
        System.out.println("Please enter id:");
        int id = scanner.nextInt();
        String response = controller.getUser(id);
        System.out.println(response);
    }

    public void createUserMenu() {
        System.out.println("Please enter name:");
        String name = scanner.next();
        System.out.println("Please enter surname:");
        String surname = scanner.next();
        System.out.println("Please enter gender (true for Male / false for Female):");
        boolean gender = scanner.nextBoolean();

        String response = controller.createUser(name, surname, gender);
        System.out.println(response);
    }

    public void weeklyAnalysisMenu() {
        System.out.println("Enter your total workout minutes this week:");
        try {
            int minutes = scanner.nextInt();
            String response = controller.getWeeklyAnalysis(minutes);
            System.out.println(response);
        } catch (Exception e) {
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }
    }

    public void calculateCaloriesMenu() {
        System.out.println("Select activity type (1: Running, 2: Swimming, 3: Gym):");
        int type = scanner.nextInt();
        System.out.println("Enter duration in minutes:");
        int duration = scanner.nextInt();

        String response = controller.calculateCalories(type, duration);
        System.out.println(response);
    }
}