package com.codegnan.main;

import java.util.Scanner;

import com.codegnan.exceptions.UserNotFoundException;
import com.codegnan.model.User;
import com.codegnan.service.UserService;
import com.codegnan.service.UserServiceImpl;
public class UserApp {


    public static void main(String[] args) {

        UserService service = new UserServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== USER LOGIN & REGISTRATION SYSTEM =====");
            System.out.println("1. Register User");
            System.out.println("2. Login User");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    User newUser = new User(username, password, email);
                    service.registerUser(newUser);
                    System.out.println("Registration Successful!");
                    break;

                case 2:
                    System.out.print("Enter username: ");
                    String uname = sc.nextLine();

                    System.out.print("Enter password: ");
                    String pwd = sc.nextLine();

                    try {
                        User loggedUser = service.loginUser(uname, pwd);
                        System.out.println("Login Successful! Welcome " + loggedUser.getUsername());
                    } catch (UserNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
