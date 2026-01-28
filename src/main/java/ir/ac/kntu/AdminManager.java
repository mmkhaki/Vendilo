package ir.ac.kntu;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

public class AdminManager {

    private List<Admin> admins = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private Sellermanager sellermanager = new Sellermanager();
    private User user = new User();
    private Supportmanager supportmanager = new Supportmanager();
    private Adminusermanager adminumanager = new Adminusermanager();
    private Adminsellermanager adminsmanager = new Adminsellermanager();
    private Adddiscount adddiscount = new Adddiscount();

    public AdminManager() {
        if (admins.isEmpty()) {
            addAdmin("admin", "1234");
        }
    }

    public void registerAdmin() {
        System.out.println("Enter username");
        String name = scanner.next();
        System.out.println("Enter password");
        String pass = scanner.next();
        for (Admin admin : admins) {
            if (admin.getUsername().equals(name)) {
                System.out.println("Repeated username!! Try again");
                return;
            }

        }
        addAdmin(name, pass);
        System.out.println("Add Successfully");
    }

    public void addAdmin(String username, String password) {
        Admin newadmin = new Admin();
        newadmin.setUsername(username);
        newadmin.setPassword(password);
        admins.add(newadmin);
    }

    public Admin loginAdmin() {
        System.out.println("Enter username");
        String name = scanner.next();
        System.out.println("Enter password");
        String pass = scanner.next();
        for (Admin admin : admins) {
            if (admin.getUsername().equals(name) && admin.getPassword().equals(pass)) {
                System.out.println("Hello " + name + " Wellcome");
                return admin;
            }

        }
        return null;
    }

    public void firstMenu() {
        System.out.println("Admin Menu\n 1.Sign up\t2.Log in\t3.Back");
        int req = scanner.nextInt();
        switch (req) {
            case 1:
                registerAdmin();
                break;
            case 2:
                Admin admin1 = loginAdmin();
                if (admin1 != null) {
                    System.out.println("Wellcome " + admin1.getUsername());
                    secoundMenu(admin1);
                } else {
                    System.out.println("We dont have admin with this info try again");
                    return;
                }
                break;
            case 3:
                break;
            default:
                System.out.println("Invalid Number!!!");
        }

    }

    public void deleteAdmin(Admin admin) {
        admins.remove(admin);
    }

    public void addDiscount1(String code, int type, Discount newdiscount) {
        newdiscount.setCode(code);
        newdiscount.setType(type);
    }

    public void addDiscount2(double percent, int number, User user, Discount newdiscount) {
        newdiscount.setPercent(percent);
        newdiscount.setNumber(number);
        user.addDiscount(newdiscount);
    }

    public void secoundMenu(Admin admin) {
        System.out.println(
                "Admin Menu\n1.Users manager\t2.Sellers performance\t3.Users performance\t4.Add discount\t5.Public message\t6.Back");
        int req = scanner.nextInt();
        switch (req) {
            case 1 -> {
                System.out.println(
                        "Users manager\n1.Customers list\t2.Sellers list\t3.Supports list\t4.Admins list\t5.Back");
                int req1 = scanner.nextInt();
                switch (req1) {
                    case 1 -> adminumanager.userManager(user);
                    case 2 -> adminsmanager.sellermanager(sellermanager);
                    case 3 -> supportList();
                    case 4 -> adminList();
                    case 5 -> {
                        return;
                    }
                    default -> {
                        System.out.println("Invalid number");
                    }
                }
            }
            case 2 -> sellerPerformance();
            case 3 -> userPerformance(admin);
            case 4 -> adddiscount.addPublicDiscount();
            case 5 -> publicMessage();
            case 6 -> firstMenu();
            default -> {
                System.out.println("Invalid number");
            }
        }
    }

    private void registertovendilo(User user, int month) {
        if (month == 1) {
            user.setIsinvendilo(true);
            user.setSubscription(month);
            LocalDate now = LocalDate.now();
            user.setRgvendate(now);
            LocalDate expire = now.plusMonths(1);
            user.setExvendate(expire);
        } else if (month == 3) {
            user.setIsinvendilo(true);
            user.setSubscription(month);
            LocalDate now = LocalDate.now();
            user.setRgvendate(now);
            LocalDate expire = now.plusMonths(3);
            user.setExvendate(expire);
        } else if (month == 12) {
            user.setIsinvendilo(true);
            user.setSubscription(month);
            LocalDate now = LocalDate.now();
            user.setRgvendate(now);
            LocalDate expire = now.plusMonths(12);
            user.setExvendate(expire);
        }
    }

    public void publicMessage(String messagetext, LocalDate date) {
        Message publicmessage = new Message();
        publicmessage.setDate(date);
        publicmessage.setMessage(messagetext);
        publicmessage.setTopic("public");
        publicmessage.setRequest(null);
        if (!User.getUsers().isEmpty()) {
            for (User user : User.getUsers()) {
                user.addMessage(publicmessage);
            }
        }
        if (!supportmanager.getSupports().isEmpty()) {
            for (Support support : supportmanager.getSupports()) {
                support.addMessage(publicmessage);
            }
        }
        if (!sellermanager.getSellers().isEmpty()) {
            for (Seller seller : sellermanager.getSellers()) {
                seller.addMessage(publicmessage);
            }
        }
    }

    public void setAccessibilitySupport(Support support) { /// edit with daniiii
        System.out.println("Fill the Accessibility fileds \\n" + "Product quality report(1.can 2.can't)");
        accessibility(support);
        mismatch(support);
        setting(support);
        System.out.println("Failure to receive order(1.can 2.can't)");
        int req11 = scanner.nextInt();
        switch (req11) {
            case 1:
                support.setReceiveorder(true);
                break;
            case 2:
                break;
            default:
                System.out.println("Invalid number!!!");
                setAccessibilitySupport(support);
        }
    }

    public void accessibility(Support support) {
        int req12 = scanner.nextInt();
        switch (req12) {
            case 1 -> support.setProductquality(true);
            default -> {
                System.out.println("Invalid number!!!");
                setAccessibilitySupport(support);
            }
        }
    }

    public void mismatch(Support support) {
        System.out.println("Order mismatch(1.can 2.can't)");
        int req9 = scanner.nextInt();
        switch (req9) {
            case 1:
                support.setOrdermismatch(true);
                break;
            case 2:
                break;
            default:
                System.out.println("Invalid number!!!");
                setAccessibilitySupport(support);
        }
    }

    public void setting(Support support) {
        System.out.println("Setting(1.can 2.can't)");
        int req10 = scanner.nextInt();
        switch (req10) {
            case 1 -> support.setSetting(true);
            case 2 -> {
            }
            default -> {
                System.out.println("Invalid number!!!");
                setAccessibilitySupport(support);
            }
        }
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void supportList() {
        System.out.println("Supports\n1.Show\t2.Edit\t3.Remove\t4.Add\t5.Back");
        int req7 = scanner.nextInt();
        switch (req7) {
            case 1 -> {
                for (Support support : supportmanager.getSupports()) {
                    System.out.println("User name: " + support.getUsername() + " Password: "
                            + support.getPassword());
                }
            }
            case 2 -> editSupportlist();
            case 3 -> removeSupportlist();
            case 4 -> addSupportlist();
            case 5 -> System.out.println("Back");
            default -> {
                System.out.println("Invalid number!!!!!!!!");
            }
        }
    }

    public void editSupportlist() {
        System.out.println("Enter username");
        String spusername = scanner.next();
        for (Support support : supportmanager.getSupports()) {
            if (spusername.equals(support.getUsername())) {
                System.out.println("Enter new username");
                String newspusername = scanner.next();
                System.out.println("Enter new password");
                String newsupportpass = scanner.next();
                support.setUsername(newspusername);
                support.setPassword(newsupportpass);
                System.out.println("\n Edit successfully");
                break;
            }
        }
        System.out.println("Ivalid Info!!!!!!!");
    }

    public void removeSupportlist() {
        System.out.println("Enter username");
        String spusername1 = scanner.next();
        for (Support support : supportmanager.getSupports()) {
            if (spusername1.equals(support.getUsername())) {
                System.out.println(support.getUsername() + " Delete successfully");
                supportmanager.removeSupport(support);
                break;
            }
        }
        System.out.println("Ivalid Info!!!!!!!");
    }

    public void addSupportlist() {
        System.out.println("Enter username");
        String supportuser = scanner.next();
        System.out.println("Enter password");
        String supportpass = scanner.next();
        for (Support support : Supportmanager.getSupports()) {
            if (support.getUsername().equals(supportuser)) {
                System.out.println("Repeated username!!!");
                break;
            }
        }
        Support newsupport = new Support();
        newsupport.setUsername(supportuser);
        newsupport.setPassword(supportpass);
        setAccessibilitySupport(newsupport);
        supportmanager.addSupport(newsupport);
        System.out.println(newsupport.getUsername() + " " + newsupport.getPassword()
                + " Add successfully");
    }

    public void adminList() {
        System.out.println("Admins\n1.Show\t2.Edit\t3.Remove\t4.Add\t5.Back");
        int req4 = scanner.nextInt();
        switch (req4) {
            case 1 -> {
                System.out.println("Admins\n");
                for (Admin admin1 : admins) {
                    System.out.println(admin1.getUsername() + " " + admin1.getPassword());
                }
            }
            case 2 -> editAdminlist();
            case 3 -> {
                removeAdminlist();
                System.out.println("Invalid Email!!!!!");
            }
            case 4 -> {
                registerAdmin();
                System.out.println("Back");
            }
            case 5 -> {
                System.out.println("Back");
            }
            default -> {
                System.out.println("Invalid number!!!!!!!!");
            }
        }
    }

    public void editAdminlist() {
        System.out.println("Enter username: ");
        String adminuser = scanner.next();
        for (Admin admin1 : admins) {
            if (adminuser.equals(admin1.getUsername())) {
                System.out.println("Username: " + admin1.getUsername() + " Password: "
                        + admin1.getPassword());
                System.out.println("Enter new username: ");
                String neweusername = scanner.next();
                System.out.println("Enter new password: ");
                String newpass1 = scanner.next();
                admin1.setUsername(neweusername);
                admin1.setPassword(newpass1);
                break;
            }
            System.out.println("Invalid Email!!!!!");
        }
    }

    public void removeAdminlist() {
        System.out.println("Enter username: ");
        String adminuser1 = scanner.next();
        for (Admin admin1 : admins) {
            if (adminuser1.equals(admin1.getUsername())) {
                System.out.println(admin1.getUsername() + " Remove Successfully");
                admins.remove(admin1);
                break;
            }
        }
    }

    public void sellerPerformance() {
        System.out.println("Sellers performance\n 1.show\t2.edit\t3.back");
        int req5 = scanner.nextInt();
        switch (req5) {
            case 1 -> {
                for (Seller seller : sellermanager.getSellers()) {
                    System.out.println(seller.getName() + " " + seller.getCode() + " " + seller.getAllincome());
                }
            }
            case 2 -> sellerperformanceEdit();
            case 3 -> {
            }
            default -> {
                System.out.println("Invalid number!!!!!!!");
            }
        }
    }

    public void sellerperformanceEdit() {
        System.out.println("Enter seller code:");
        String sellercode = scanner.next();
        for (Seller seller : sellermanager.getSellers()) {
            if (sellercode.equals(seller.getCode())) {
                System.out.println(
                        seller.getName() + " " + seller.getCode() + " " + seller.getAllincome());
                System.out.println("Do you want to reward?(1.yes 2.no)");
                int req6 = scanner.nextInt();
                switch (req6) {
                    case 1 -> {
                        System.out.println("Enter your reward:");
                        int reward = scanner.nextInt();
                        int newbalance = seller.getBalancewallet() + reward;
                        seller.setBalancewallet(newbalance);
                        System.out.println("New balance: " + seller.getBalancewallet());
                    }
                    case 2 -> System.out.println("Back");
                    default -> {
                        System.out.println("Invalid number!!!!!!!!!");
                    }
                }
            }
        }
        System.out.println("Invalid code!!!!!");
    }

    public void userPerformance(Admin admin1) {
        System.out.println("Users performance");
        for (User user : User.getUsers()) {
            System.out.println(user.getEmail() + " Total shoping:" + user.getTotalshoping());
        }
        System.out.println("1.Add Discount\t2.Register to vendilo+\t3.Back");
        int req8 = scanner.nextInt();
        switch (req8) {
            case 1 -> userperformaneAddDiscount(admin1);
            case 2 -> userperformanceVendilo();
            case 3 -> System.out.println("Back");
            default -> {
                System.out.println("Invalid number");
            }
        }
    }

    public void userperformaneAddDiscount(Admin admin1) {
        String useremail = scanner.next();
        for (User user : User.getUsers()) {
            if (user.getEmail().equals(useremail)) {
                System.out.println("Add discount\nEnter code:");
                String discode1 = scanner.next();
                System.out.println("Enter type(1or2):");
                int distype1 = scanner.nextInt();
                System.out.println("Enter percent(without%):");
                double dispercent1 = scanner.nextDouble();
                System.out.println("Enter number:");
                int disnumber1 = scanner.nextInt();
                Message message = new Message();
                LocalDate todaydate = LocalDate.now();
                message.setDate(todaydate);
                message.setMessage("Admin set a special discount for you");
                message.setTopic("discount");
                message.setUser(user);
                user.addMessage(message);
                Discount newdiscount = new Discount();
                addDiscount1(discode1, distype1, newdiscount);
                addDiscount2(dispercent1, disnumber1, user, newdiscount);
                secoundMenu(admin1);
            }
        }
    }

    public void userperformanceVendilo() {
        System.out.println("Enter user email:");
        String reqemail = scanner.next();
        for (User user : User.getUsers()) {
            if (user.getEmail().equals(reqemail)) {
                System.out.println(
                        "1.(1 month subscription)\n2.(3 month subscription)\n3.(12 month subscription)\n4.Back");
                int req21 = scanner.nextInt();
                switch (req21) {
                    case 1 -> registertovendilo(user, 1);
                    case 2 -> registertovendilo(user, 3);
                    case 3 -> registertovendilo(user, 12);
                    case 4 -> {
                    }
                    default -> {
                        System.out.println("Invalid number!!!!!");
                    }
                }
            }
        }
    }

    public void publicMessage() {
        System.out.println("Public message\nEnter your Message:");
        String textmessage1 = scanner.next();
        scanner.nextLine();
        LocalDate now = LocalDate.now();
        publicMessage(textmessage1, now);
        System.out.println("Send Successfully");
    }
}
