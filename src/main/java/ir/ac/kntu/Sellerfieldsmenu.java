package ir.ac.kntu;

import java.util.Scanner;
import java.util.List;

public class Sellerfieldsmenu {
    private Scanner scanner = new Scanner(System.in);
    private Seller seller;
    private Productfield productfield = new Productfield();
    private static List<Order> allorders = Support.getAllorders();

    public Sellerfieldsmenu(Seller loggedInSeller) {
        this.seller = loggedInSeller;
    }

    public void show() {
        boolean bool = true;
        System.out.println("\nWellcome to your shop");
        while (bool) {
            System.out.println(
                    "\n1.Products \t 2.Wallet \t 3.Orders\t4.reports(html)\t5.Messages \t 6.Lognout\n \nWhich fields do you want to go");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("\nproducts field");
                    productfield.showmenu();
                }
                case 2 -> showWallet();
                case 3 -> showsellerorders();
                case 4 -> System.out.println("deleted");
                case 5 -> {
                    System.out.println("Your Messages");
                    for (Message message : seller.getMessages()) {
                        System.out.println(message.getTopic() + " " + message.getDate() + " " + message.getMessage());
                    }
                }
                case 6 -> {
                    System.out.println("You logout successfully");
                    bool = false;
                }
                default -> {
                    System.out.println("Invalid Number Try again");
                    show();
                }
            }
        }
    }

    private void showWallet() {
        System.out.println("Wallet\n1.Show Balance\t2.Withdraw");
        int req2 = scanner.nextInt();
        switch (req2) {
            case 1 -> System.out.println("Your balance is " + seller.getBalancewallet());
            case 2 -> {
                System.out.print("\nEnter your price:");
                int withraw = scanner.nextInt();
                if (withraw > seller.getBalancewallet()) {
                    System.out.println("You cant withdraw , its much more than your balance");
                } else {
                    int newbalance = seller.getBalancewallet() - withraw;
                    seller.setBalancewallet(newbalance);
                    System.out.println("Withdraw successfully");
                }

            }

            default -> System.out.println("Invalid number");
        }
    }

    private void showsellerorders() {
        System.out.println("Orders");
        if (!allorders.isEmpty()) {
            for (Order order : allorders) {
                System.out.println(
                        order.getUser().getFirstName() + " " + order.getUser().getEmail() + " " + order.getDate());
                System.out.println("User name: " + order.getUser().getFirstName());
                System.out.println("User Address: " + order.getUser().getAddresses().get(0).getTitle()); // تکمیل
                System.out.println("Order cost: " + "6200");
                System.out.println("Order shiping cost: " + "200");
                Showbooks showbooks = new Showbooks(order.getUser().getCartBooks());
                Showlaptops showlaptops = new Showlaptops(order.getUser().getCartLaptops());
                Showmobiles showmobiles = new Showmobiles(order.getUser().getCartMobiles());
                showbooks.show();
                showlaptops.show();
                showmobiles.show();
            }
        } else {
            System.out.println("No order :)");
        }
    }
}
