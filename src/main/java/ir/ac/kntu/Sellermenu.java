package ir.ac.kntu;

import java.util.Scanner;

public class Sellermenu {
    private Scanner scanner = new Scanner(System.in);
    // private Checker check = new Checker();

    public void showSellerMenu() {
        Sellermanager manager = new Sellermanager();
        System.out.println("\nSeller Menu:");
        System.out.println("1. Sign Up \t 2. Sign In \t 3. Back");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                Sellersignupmenu sellersignupmenu = new Sellersignupmenu(manager);
                sellersignupmenu.show();

                break;
            case 2:
                Sellerloginmenu sellerloginmenu = new Sellerloginmenu(manager);
                sellerloginmenu.show();

                break;
            case 3:

                return;
            default:
                System.out.println("Invalid choice!");
        }
    }
}