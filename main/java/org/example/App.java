package org.example;

import org.example.dao.UserDao;
import org.example.dao.UserDaoImpl;
import org.example.entities.User;
import org.example.service.HibernateUtil;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App
{
    public static void main( String[] args )
    {

        try (Scanner sc = new Scanner(System.in)) {
            boolean run = true;
            while (run) {
                printMenu();
                String cmd = sc.nextLine().trim();
                try {
                    switch (cmd) {
                        case "1" -> createUser(sc);
                        case "2" -> readUser(sc);
                        case "3" -> listUsers();
                        case "4" -> updateUser(sc);
                        case "5" -> deleteUser(sc);
                        case "0" -> run = false;
                        default -> System.out.println("Unknown command");
                    }
                } catch (Exception ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            }
        } finally {
            HibernateUtil.shutdown();
        }
        System.out.println("Exit.");
    }

    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Create user");
        System.out.println("2. Find user by ID");
        System.out.println("3. List all users");
        System.out.println("4. Update user");
        System.out.println("5. Delete user");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }

    private static void createUser(Scanner sc) {
        System.out.print("First name: ");
        String firstName = sc.nextLine().trim();
        System.out.print("Last name: ");
        String lastName = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        Long id = userDaoImpl.create(new User(firstName, lastName, email));
        System.out.println("User created with ID = " + id);
    }

    private static void readUser(Scanner sc) {
        System.out.print("ID: ");
        Long id = Long.parseLong(sc.nextLine().trim());
        Optional<User> u = userDaoImpl.findById(id);
        System.out.println(u.map(Object::toString).orElse("Not found"));
    }

    private static void listUsers() {
        List<User> users = userDaoImpl.findAll();
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            users.forEach(System.out::println);
        }
    }

    private static void updateUser(Scanner sc) {
        System.out.print("ID: ");
        Long id = Long.parseLong(sc.nextLine().trim());
        Optional<User> u = userDaoImpl.findById(id);
        if (u.isEmpty()) {
            System.out.println("User not found.");
            return;
        }
        User user = u.get();

        System.out.print("New first name (" + user.getFirstName() + "): ");
        String firstName = sc.nextLine().trim();
        if (!firstName.isEmpty()) user.setFirstName(firstName);

        System.out.print("New last name (" + user.getLastName() + "): ");
        String lastName = sc.nextLine().trim();
        if (!lastName.isEmpty()) user.setLastName(lastName);

        System.out.print("New email (" + user.getEmail() + "): ");
        String email = sc.nextLine().trim();
        if (!email.isEmpty()) user.setEmail(email);

        userDaoImpl.update(user);
        System.out.println("User updated.");
    }

    private static void deleteUser(Scanner sc) {
        System.out.print("ID: ");
        Long id = Long.parseLong(sc.nextLine().trim());
        userDaoImpl.delete(id);
        System.out.println("Deleted (if existed).");
    }

}
