package ir.ac.kntu;

import java.util.Scanner;

public class Adminusermanager {
    private Checker check = new Checker();
    private Scanner scanner = new Scanner(System.in);

    public void userManager(User user) {
        System.out.println("Customers\n1.Show\t2.Edit\t3.Remove\t4.Back");
        int req2 = scanner.nextInt();
        switch (req2) {
            case 1:
                System.out.println("Customers\n");
                for (User user1 : user.getUsers()) {
                    System.out
                            .println(user1.getFirstName() + " " + user1.getLastName() + user1.getEmail());
                }
                break;
            case 2:
                edit(user);
                break;
            case 3:
                remove(user);
                break;
            case 4:
                // قسمت بک در توابع باید ساخته بشود
                System.out.println("Back");
                break;
            default:
                System.out.println("Invalid number!!!!!!!!");
        }
    }

    public void edit(User user) {
        System.out.println("Enter email: ");
        String customerEmail = scanner.next();
        for (User user2 : user.getUsers()) {
            if (customerEmail.equals(user2.getEmail())) {
                System.out.println(
                        "Email: " + user2.getEmail() + " Password: " + user2.getPassword());
                System.out.println("Enter new email: ");
                String newemail = scanner.next();
                System.out.println("Enter new password: ");
                String newpass = scanner.next();
                if (check.emailChecker(newemail) && check.passwordChecker(newpass)) {
                    user2.setPassword(newpass);
                    user2.setEmail(newemail);
                    break;
                } else {
                    System.out.println("Invalid format for email or password");
                }
            }
            System.out.println("Invalid Email!!!!!");
        }
    }

    public void remove(User user) {
        System.out.println("Enter email: ");
        String customerEmail1 = scanner.next();
        for (User user3 : user.getUsers()) {
            if (user3.getEmail().equals(customerEmail1)) {
                System.out.println(user3.getFirstName() + " Remove Successfully");
                user3.getUsers().remove(user3);
                break;
                // هر جایی که لیست کاربران باشه باید حذف بشه
            }
        }
        System.out.println("Invalid Email!!!!!");
    }
}
