package ir.ac.kntu;

import java.util.Scanner;

public class SettingUser {
    private static Scanner scanner = new Scanner(System.in);
    private static Checker check = new Checker();

    public static void setting(User user) {
        System.out.println(
                "Whitch field do you want to edit\n1.Name\t2.Lastname\t3.Phonenumber\t4.Email\t5.Password\t6.quit");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1 -> cas1Info(user);
            case 2 -> case2Info(user);
            case 3 -> case3Info(user);
            case 4 -> case4Info(user);
            case 5 -> case5Info(user);
            case 6 -> {
                System.out.println("Quit");
                return;
            }
            default -> {
                System.out.println("invalid choice");
            }
        }
    }

    private static void case5Info(User user) {
        boolean boole1 = true;
        while (boole1) {
            System.out.println("Your pass: " + user.getPassword());
            System.out.print("Enter your new pass :");
            String pass = scanner.next();
            if (check.passwordChecker(pass)) {
                boole1 = false;
                user.setPassword(pass);
                System.out.println("\nDone");
            } else {
                System.out.println("Invalid Format try again");
            }
        }
    }

    private static void case4Info(User user) {
        boolean boole = true;
        while (boole) {
            System.out.println("Your email: " + user.getEmail());
            System.out.print("Enter your new Email :");
            String email = scanner.next();
            if (check.emailChecker(email)) {
                boole = false;
                user.setEmail(email);
                System.out.println("\nDone");
            } else if (User.checkUserExists(email)) {
                System.out.println("Try another email its Repetitive");
            } else {
                System.out.println("Invalid Format try again");
            }
        }
    }

    private static void case3Info(User user) {
        boolean boole = true;
        while (boole) {
            System.out.println("Your phone: " + user.getPhoneNumber());
            System.out.print("Enter your new phone :");
            String phone = scanner.next();
            if (check.phoneChecker(phone)) {
                user.setPhoneNumber(phone);
                System.out.println("\nDone");
                boole=false;
            } else {
                System.out.println("Invalid format Try again!!");
            }
        }

    }

    private static void case2Info(User user) {
        System.out.println("Your lastnamename: " + user.getLastName());
        System.out.print("Enter your new Lastname :");
        String last = scanner.next();
        user.setLastName(last);
        System.out.println("\nDone");
    }

    private static void cas1Info(User user) {
        System.out.println("Your name: " + user.getFirstName());
        System.out.print("Enter your new name :");
        String name = scanner.next();
        user.setFirstName(name);
        System.out.println("\nDone");
    }
}
