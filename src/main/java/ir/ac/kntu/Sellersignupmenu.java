package ir.ac.kntu;

import java.util.Scanner;

public class Sellersignupmenu {
    private Scanner scanner = new Scanner(System.in);
    private Checker check = new Checker();
    private Sellermanager manager;

    public Sellersignupmenu(Sellermanager manager) {
        this.manager = manager;
    }

    public void show() {
        Sellermenu sellermenu = new Sellermenu();
        System.out.println("Please fill the fields");
        System.out.print("name: ");
        String name = scanner.next();
        System.out.print("lastname: ");
        String lastname = scanner.next();
        System.out.print("title: ");
        String title = scanner.next();
        System.out.print("idnumber: ");
        String idnumber = scanner.next();
        System.out.print("phonenumber: ");
        String phonenumber = scanner.next();
        System.out.print("password: ");
        String password = scanner.next();
        System.out.print("city: ");
        String city = scanner.next();
        if (check.passwordChecker(password) && check.phoneChecker(phonenumber)) {
            manager.signup1(name, lastname, title, idnumber); // خطر استاتیک
            manager.signup2(phonenumber, password, city); // خطر استاتیک
            sellermenu.showSellerMenu();
        } else {
            System.out.println("Invalid format for phone or pass");
            sellermenu.showSellerMenu();
        }

    }

}