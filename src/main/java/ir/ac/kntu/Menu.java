package ir.ac.kntu;

import java.time.LocalDate;
// import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Menu {

    private Scanner scanner = new Scanner(System.in);
    private Checker check = new Checker();
    private Supportmenu supportmenu = new Supportmenu();
    private AdminManager adminManager = new AdminManager();
    // private Supportmanager supportmanager=new Supportmanager();

    // private DateTimeFormatter dateTimeFormatter =
    // DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public void showMainMenu() {
        while (true) {
            System.out.println("\nWelcome! Please select your role:");
            System.out.println("1. User \t 2. Seller \t 3. Support \t 4.Admin\t 5. Exit");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    showUserMenu();
                    break;
                case 2:
                    Sellermenu sellermenu = new Sellermenu();
                    sellermenu.showSellerMenu();
                    break;
                case 3:
                    supportFirstMenu();
                    break;
                case 4:
                    adminManager.firstMenu();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void supportFirstMenu() {
        System.out.println("Support Login");
        System.out.print("Username: ");
        String adminname = scanner.next();
        System.out.print("Password: ");
        scanner.nextLine();
        String adminpass = scanner.next();
        for (Support support : Supportmanager.getSupports()) {
            if (support.getUsername().equals(adminname) && support.getPassword().equals(adminpass)) {
                System.out.println("Hi " + adminname);
                supportmenu.showSupportMenu(support);
                return;
            }
        }
        System.out.println("Wrong info!!!!");

    }

    private void showUserMenu() {
        System.out.println("\nUser Menu:");
        System.out.println("1. Sign Up \t 2. Sign In \t 3. Back");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                registerUser();
                break;
            case 2:
                loginUser1();
                break;
            case 3:
                return;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private void registerUser() {
        System.out.println("\nRegistration:\nFirst Name: ");
        String firstName = scanner.next();
        System.out.println("Last Name: ");
        String lastName = scanner.next();
        System.out.println("Phone Number: ");
        String phone = scanner.next();
        System.out.println("Email: ");
        String email = scanner.next();
        if (!check.emailChecker(email)) {
            System.out.println("Invalid email format! Try again please");
            return;
        }
        System.out.print("Password: ");
        String password = scanner.next();
        checkphone(phone);
        checkPass(password);
        if (User.checkUserExists(email)) {
            System.out.println("Email already registered! Try again please");
            return;
        }
        User user = new User();
        user.addUser1(firstName, lastName, email, phone);
        user.addUser2(password);
        System.out.println("Wellcome Dear " + firstName + " " + lastName);
        showUserMenu();
    }

    private void checkphone(String phone) {
        if (!check.phoneChecker(phone)) {
            System.out.println("Invalid phone format! Try again please");
        }
    }

    private void checkPass(String password) {
        if (!check.passwordChecker(password)) {
            System.out.println("Invalid password format! Try again please");
            return;
        }
    }

    private void loginUser1() {
        System.out.println("\nLogin:");
        System.out.print("Email: ");
        String email = scanner.next();
        System.out.print("Password: ");
        String password = scanner.next();
        // LocalDateTime date = LocalDateTime.now();
        User user = User.login(email, password);
        if (user == null) {
            System.out.println("Invalid email or password!");
            return;
        }

        Usercart usercart = new Usercart(user);
        Request requestuser = new Request(user);
        System.out.println("Login successful! Welcome " + user.getFirstName());
        loginUser2(user, usercart, requestuser);

    }

    private void loginUser2(User user, Usercart usercart, Request requestuser) { /// change with dani all
        boolean bool1 = true;
        if (user != null) {
            while (bool1) {
                System.out.println("\nChoose one of your fields\nFields\n"
                        + "\n 1.Searching \t 2.Cart \t 3.Adresses \t 4.Wallet \t 5.Orders \t 6.setting \t 7.Support\t 8.My discount code \t 9.Vendilo+ 10.Messages \t 11.Sign out");
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1 -> {
                        showUserSearching(user, usercart);
                        System.out.println(usercart.getPrice());
                    }
                    case 2 -> usercart.showcart();
                    case 3 -> showUserAddress();
                    case 4 -> showUserWallet(user);
                    case 5 -> showUserOrders(user);
                    case 6 -> SettingUser.setting(user);
                    case 7 -> showUserSupport(user, requestuser);
                    case 8 -> case8(user);
                    case 9 -> showVendiloplus(user);
                    case 10 -> case10(user);
                    case 11 -> {
                        return;
                    }
                    default -> System.out.println("Invalid request");
                }
            }
        } else {
            System.out.println("Invalid email or password!");
        }
    }

    public void case8(User user) {
        if (user.getDiscounts().isEmpty()) {
            System.out.println("No discount code :)");
            return;
        }
        System.out.println("Your Discounts");
        for (Discount discount : user.getDiscounts()) {
            System.out.println("Code:" + discount.getCode() + " Number:" + discount.getNumber()
                    + " Percent:" + discount.getPercent() + " Type:" + discount.getType());
        }
    }

    public void case10(User user) {
        System.out.println(
                "Your Messages(1.show all message 2.show request message 3.show discount message)");
        int req2 = scanner.nextInt();
        switch (req2) {
            case 1 -> case101(user);
            case 2 -> {
                for (Message message : user.getMessages()) {
                    if ("request".equals(message.getTopic())) {
                        System.out.println("Topic: " + message.getTopic() + " Message: "
                                + message.getMessage() + " Date: " + message.getDate());
                        System.out.println("Do you want to show more??(1.yes 2.no)");
                        int req3 = scanner.nextInt();
                        switch (req3) {
                            case 1:
                                Request request1 = message.getRequest();
                                System.out.println(request1.getUser().getEmail() + " Problem-> "
                                        + request1.getProblem() + " Des-> " + request1.getDescription()
                                        + " Status-> "
                                        + request1.getStatus());
                            case 2:
                                break;
                            default:
                                System.out.println("Invalid number!!!!!!!");
                        }
                    }
                }
            }
            case 3 -> case103(user);
            default -> System.out.println("Invalid number");
        }
    }

    public void case101(User user) {
        int kar = 1;
        for (Message message : user.getMessages()) {
            System.out.println(
                    kar + "_ Topic: " + message.getTopic() + " Date: " + message.getDate());
            kar++;
        }
        System.out.println("Select Message(Enter number (0 for exit))");
        int req13 = scanner.nextInt();
        if (req13 == 0) {
            return;
        }
        for (int i = 0; i < user.getMessages().size(); i++) { /// change with daniiiii/// *************
            if (!user.getMessages().isEmpty() && req13 != 0) {
                Message message1 = new Message();
                message1 = user.getMessages().get(req13 - 1);
                System.out.println(kar + "_ Topic: " + message1.getTopic() + " Message: "
                        + message1.getMessage() + " Date: " + message1.getDate());
                break;
            }
        }
    }

    public void case103(User user) {
        for (Message message : user.getMessages()) {
            if ("discount".equals(message.getTopic())) {
                System.out.println(message.getTopic() + " " + message.getMessage()
                        + " " + message.getDate());
            }
        }
        int req20 = scanner.nextInt();
        for (int i = 0; i < user.getMessages().size(); i++) { //// change with daniiiii
            if (!user.getMessages().isEmpty()) {
                Message message2 = new Message();
                message2 = user.getMessages().get(req20 - 1);
                System.out.println("_ Topic: " + message2.getTopic() + " Message: "
                        + message2.getMessage() + " Date: " + message2.getDate());
                return;
            }
        }

    }

    private void showUserSearching(User user, Usercart usercart) {
        Usersearch usersearch = new Usersearch();
        System.out.println("\nSearching");
        if (user.isIsinvendilo()) {
            usersearch.showproductsvendiloplus();
        } else {
            usersearch.showproducts();
        }
        System.out.println("\nWhat do you want to add your cart");
        // boolean bool = true;
        String search;
        do {
            System.out.println("Tell me your product that you want to buy (0 for quit)");
            search = scanner.next();
            if (!"0".equals(search)) {
                usersearch.selectproduct(search, user);
                // usercart.proccessing();
            }
        } while (!"0".equals(search));
        usercart.proccessing(user);
        usersearch.clean();
    }

    private void showUserAddress() {
        System.out.println("\nAddress\n1.Show\t2.Add\t3.Edit\t4.Remove\t5.Back");
        int request = scanner.nextInt();
        switch (request) {
            case 1:
                User.showAddress();
                break;
            case 2:
                userAddAddress();
                break;
            case 3:
                userEditAddress();
                break;
            case 4:
                System.out.println("Enter your title that you want remove :");
                String request1 = scanner.next();
                User.deleteAddress(request1);
                break;
            case 5:
                break;
            default:
                System.out.println("Invalid number");
                System.out.println("Please log in again");
                return;
        }
    }

    private void userAddAddress() {
        System.out.print("Title : ");
        String title = scanner.next();
        System.out.print("City : ");
        String city = scanner.next();
        System.out.print("State : ");
        String state = scanner.next();
        System.out.print("Des : ");
        String des = scanner.next();
        new Address().addAddress(title, city, state, des);
    }

    private void showVendiloplus(User user) {
        System.out.println("Wellcome to Vendilo plus");
        if (user.isIsinvendilo()) {
            System.out.println("Register date: " + user.getRgvendate());
            System.out.println("Expiration date: " + user.getExvendate());
            System.out.println("Status : Active");
            System.out.println("Subscription time:" + user.getSubscription() + " Month");
        } else {
            System.out.println("You don't have any subscription");
            System.out.println("1.Buy subscription\t2.Back");
            int req4 = scanner.nextInt();
            switch (req4) {
                case 1:
                    buySub(user);/// cahnfe with daniii
                    break;
                case 2:
                    break;
                default:
                    System.out.println("Invalid number!!!!!");
                    showVendiloplus(user);
                    break;
            }
        }
    }

    private void buySub(User user) {
        System.out.println(
                "1.(1 month subscription ->1000)\n2.(3 month subscription ->2700)\n3.(12 month subscription ->10000)\n4.Back");
        int req5 = scanner.nextInt();
        switch (req5) {
            case 1:
                registertovendilo(user, 1);
                break;
            case 2:
                registertovendilo(user, 3);
                break;
            case 3:
                registertovendilo(user, 12);
                break;
            case 4:
                break;
            default:
                System.out.println("Invalid number!!!!!");
                showVendiloplus(user);
                break;
        }
    }

    private void registertovendilo(User user, int month) {
        checkOneMonth(user, month);// change with daniiii
        if (month == 3 && user.getBalancewallet() >= 2700) {
            user.setIsinvendilo(true);
            user.setSubscription(month);
            int newbalance = user.getBalancewallet() - 2700;
            user.setBalancewallet(newbalance);
            LocalDate now = LocalDate.now();
            user.setRgvendate(now);
            LocalDate expire = now.plusMonths(3);
            user.setExvendate(expire);
        } else if (month == 12 && user.getBalancewallet() >= 10000) {
            user.setIsinvendilo(true);
            user.setSubscription(month);
            int newbalance = user.getBalancewallet() - 10000;
            user.setBalancewallet(newbalance);
            LocalDate now = LocalDate.now();
            user.setRgvendate(now);
            LocalDate expire = now.plusMonths(12);
            user.setExvendate(expire);
        } else {
            System.out.println("please first charge your wallet");
        }
    }

    private void checkOneMonth(User user, int month) {
        if (month == 1 && user.getBalancewallet() >= 1000) {
            user.setIsinvendilo(true);
            user.setSubscription(month);
            int newbalance = user.getBalancewallet() - 1000;
            user.setBalancewallet(newbalance);
            LocalDate now = LocalDate.now();
            user.setRgvendate(now);
            LocalDate expire = now.plusMonths(1);
            user.setExvendate(expire);
        }
    }

    private void userEditAddress() {
        System.out.print("Enter your title that you want to edit : ");
        String usertitle = scanner.next();
        Address address2 = User.editAddress(usertitle);
        System.out.print("City: ");
        String newcity = scanner.next();
        System.out.print("state: ");
        String newstate = scanner.next();
        System.out.println("Description: ");
        String newdes = scanner.next();
        address2.setState(newstate);
        address2.setDescription(newdes);
        address2.setCity(newcity);

    }

    private void showUserWallet(User user) {
        System.out.println("Wallet");
        System.out.println("\n Select an item");
        System.out.println("1.Show balance\t2.charge wallet\t3.Back");
        int req = scanner.nextInt();
        scanner.nextLine();
        switch (req) {
            case 1:
                System.out.println("Your Balance is " + user.getBalancewallet());
                break;
            case 2:
                System.out.println("How much do you want to charge");
                int price = scanner.nextInt();
                scanner.nextLine();
                user.chargewallet(price);
                System.out.println("Your new Balance is " + user.getBalancewallet());
                break;
            default:
                break;
        }
    }

    private void showUserOrders(User user) {
        System.out.println("Orders");
        int counter4 = 1;
        for (Order order : user.getOrder()) {
            System.out.println("Order " + counter4);
            order.showOrder();
            counter4++;
        }
    }

    private void showUserSupport(User user, Request requestuser) {
        System.out.println("Support Fields");
        System.out.println("1.Add\t2.Show\t3.Back");
        int req1 = scanner.nextInt();
        switch (req1) {
            case 1:
                requestuser.addRequest(user);
                break;
            case 2:
                if (user.getRequests().isEmpty()) {
                    System.out.println("Its Empty :)");
                } else {
                    for (Request request2 : user.getRequests()) {
                        System.out.println(". " + "Seccsion: " + request2.getProblem() + "," + "Support message: "
                                + request2.getAnswer()
                                + "- " + request2.getStatus());
                    }
                }
                break;
            case 3:
                break;
            default:
                System.out.println("Invalid number");
                break;
        }
    }

}
