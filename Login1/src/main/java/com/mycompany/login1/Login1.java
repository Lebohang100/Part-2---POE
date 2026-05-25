/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.login1;

/**
 *
 * @author Student
 */


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Login1 {

    // Database simulation
    static Map<String, User1> users = new HashMap<>();

    // Register User
    public static String registerUser(String username,
                                      String password,
                                      String cellPhone) {

        if (username.length() < 5 || !username.contains("_")) {
            return "Username is not correctly formatted.";
        }

        if (password.length() < 8
                || !password.matches(".*[A-Z].*")
                || !password.matches(".*[0-9].*")
                || !password.matches(".*[!@#$%^&*()].*")) {

            return "Password is not correctly formatted.";
        }

        if (!cellPhone.matches("^\\+27\\d{9}$")) {
            return "Cell phone number incorrectly formatted.";
        }

        users.put(username,
                new User1(username, password, cellPhone));

        return "User successfully registered.";
    }

    // Login User
    public static boolean loginUser(String username,
                                    String password) {

        if (users.containsKey(username)) {

            User1 user = users.get(username);

            return user.getPassword().equals(password);
        }

        return false;
    }

    // Login Status
    public static String returnLoginStatus(String username,
                                           String password) {

        if (loginUser(username, password)) {
            return "Welcome to QuickChat.";
        } else {
            return "Username or password incorrect.";
        }
    }

    
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ===== REGISTRATION =====
        System.out.println("=== Registration ===");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter cell phone (+27xxxxxxxxx): ");
        String cellPhone = scanner.nextLine();

        System.out.println(registerUser(username,
                password,
                cellPhone));

        // ===== LOGIN =====
        System.out.println("\n=== Login ===");

        System.out.print("Enter username: ");
        String loginUser = scanner.nextLine();

        System.out.print("Enter password: ");
        String loginPass = scanner.nextLine();

        System.out.println(returnLoginStatus(loginUser,
                loginPass));

        // Continue only if login successful
        if (loginUser(loginUser, loginPass)) {

            System.out.println("\nWelcome to QuickChat.");

            System.out.print(
                    "How many messages would you like to send? ");

            int totalMessages = scanner.nextInt();
            scanner.nextLine();

            int option;

            do {

                System.out.println("""

                        ===== MENU =====
                        1. Send Messages
                        2. Show recently sent messages
                        3. Quit
                        """);

                System.out.print("Choose option: ");
                option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {

                    case 1:

                        for (int i = 0;
                             i < totalMessages;
                             i++) {

                            System.out.println(
                                    "\nMessage " + (i + 1));

                            System.out.print(
                                    "Enter recipient number: ");

                            String recipient =
                                    scanner.nextLine();

                            System.out.print(
                                    "Enter message: ");

                            String text =
                                    scanner.nextLine();

                            Message1 msg =
                                    new Message1(recipient,
                                            text);

                            System.out.println(
                                    msg.sentMessage());

                            if (msg.checkRecipientCell()
                                    && msg.checkMessageLength()) {

                                System.out.println(
                                        msg.printMessage());
                            }
                        }

                        System.out.println(
                                "Total messages sent: "
                                + Message1.returnTotalMessages());

                        break;

                    case 2:
                        System.out.println(
                                "Coming Soon.");
                        break;

                    case 3:
                        System.out.println(
                                "Goodbye!");
                        break;

                    default:
                        System.out.println(
                                "Invalid option.");
                }

            } while (option != 3);
        }

        scanner.close();
    }
}