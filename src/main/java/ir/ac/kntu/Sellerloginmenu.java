package ir.ac.kntu;

import java.util.Scanner;

public class Sellerloginmenu {
    private Scanner scanner = new Scanner(System.in);
    private static Scanner scanner1 = new Scanner(System.in);
    private Sellermanager manager;
    private Seller seller;

    public Seller getSeller() {
        return seller;
    }

    public void setSeller(Seller seller) {
        this.seller = seller;
    }

    public Sellerloginmenu(Sellermanager manager) {
        this.manager = manager;
    }

    public void show() {
        System.out.print("password: ");
        String pass = scanner.next();
        System.out.print("code: ");
        String code = scanner.next();
        Seller loggedInSeller = manager.login(pass, code);
        Sellerfieldsmenu sellerfieldsmenu = new Sellerfieldsmenu(loggedInSeller); // pjpjljlkjkl
        if (loggedInSeller != null) {
            loginSellerNotNull(loggedInSeller, sellerfieldsmenu);
            seller=loggedInSeller;
        } else {
            loginSellerNull(sellerfieldsmenu);
        }
    }

    private void loginSellerNull(Sellerfieldsmenu sellerfieldsmenu) {
        String pass;
        String code;
        System.out.println("\nInvalid password or code!");
        System.out.print("password: ");
        pass = scanner.next();
        System.out.print("code: ");
        code = scanner.next();
        scanner.nextLine();
        Seller loggedInSeller = manager.login(pass, code);
        if (loggedInSeller != null) {
            if (loggedInSeller.isAccessibility()) {
                System.out.println("Login successful! Welcome " + loggedInSeller.getName());
                seller=loggedInSeller;
                sellerfieldsmenu.show();
            } else {
                System.out.println("Your panel will create sonn :)");
                System.out.println("Support message : " + loggedInSeller.getSupportmessage());
            }
        } else {
            System.out.println("Invalid password or code!");
        }
    }

    private static void loginSellerNotNull(Seller loggedInSeller, Sellerfieldsmenu sellerfieldsmenu) {
        if (loggedInSeller.isAccessibility()) {
            System.out.println("Login successful! Welcome " + loggedInSeller.getName());
            sellerfieldsmenu.show();
        } else {
            if ("T1".equals(loggedInSeller.getSupportmessage())) {
                System.out.println("Your panel will create sonn :)");
                System.out.println("Please Wait");
            } else {
                System.out.println("Support message : " + loggedInSeller.getSupportmessage());
                System.out.println("Do you want to edit your prfile?(1.yes 2.no)");
                int req2 = scanner1.nextInt();
                if (req2 == 1) {
                    editSeller(loggedInSeller);
                } else {
                    return;
                }
            }
        }
    }

    private static void editSeller(Seller seller) {
        System.out.println("Please fill the fields again");
        System.out.print("name: ");
        String name = scanner1.next();
        System.out.print("lastname: ");
        String lastname = scanner1.next();
        System.out.print("title: ");
        String title = scanner1.next();
        System.out.print("idnumber: ");
        String idnumber = scanner1.next();
        System.out.print("phonenumber: ");
        String phonenumber = scanner1.next();
        System.out.print("password: ");
        String password = scanner1.next();
        System.out.print("city: ");
        String city = scanner1.next();
        seller.setName(name);
        seller.setLastname(lastname);
        seller.setTitle(title);
        seller.setIdnumber(idnumber);
        seller.setPhonenumber(phonenumber);
        seller.setPassword(password);
        seller.setCity(city);
    }
}
