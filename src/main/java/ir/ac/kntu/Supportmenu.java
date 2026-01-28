package ir.ac.kntu;

import java.util.Scanner;

public class Supportmenu {
    private Scanner scanner = new Scanner(System.in);

    public void showSupportMenu(Support support) {
        System.out.println("Support Menu\n1.Requests\t2.Orders\t3.Message\t4.Log out");
        int choice = scanner.nextInt();
        Menu menu = new Menu();
        switchSupportMenu(support, choice,menu);
    }

    public void switchSupportMenu(Support support,int choice,Menu menu) {
        switch (choice) {
            case 1:
                System.out.println("Requests");
                authentication(support);
                support.showrequests();
                break;
            case 2:
                System.out.println("Orders");
                support.showorders();
                break;
            case 3:
                System.out.println("Messages");
                for (Message message : support.getMessages()) {
                    System.out.println(message.getTopic() + " " + message.getDate() + " " + message.getMessage());
                }
                break;
            case 4:
                System.out.println("Log out Successfully");
                menu.showMainMenu();
                break;
            default:
                System.out.println("Invalid number try again");
                break;
        }
    }

    private void authentication(Support support) {
        System.out.println("Authentication Request");
        for (Seller seller : Sellermanager.getSellers()) {
            if (!seller.isAccessibility()) {
                System.out.println(seller.getName() + " " + "Access :" + seller.isAccessibility());
                System.out.println("New Access(true/false):");
                String text = scanner.next();
                if ("false".equals(text)) {
                    seller.setAccessibility(false);
                } else if ("true".equals(text)) {
                    seller.setAccessibility(true);
                } else {
                    showSupportMenu(support);
                }
                System.out.println("Give your message:");
                text = scanner.next();
                seller.setSupportmessage(text);
            }

        }
    }

}
