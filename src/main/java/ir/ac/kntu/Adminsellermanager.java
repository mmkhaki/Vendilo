package ir.ac.kntu;

import java.util.Scanner;

public class Adminsellermanager {
    private Checker check = new Checker();
    private Scanner scanner = new Scanner(System.in);

    public void sellermanager(Sellermanager sellermanager) {
        System.out.println("Sellers\n1.Show\t2.Edit\t3.Remove\t4.Back");
        int req3 = scanner.nextInt();
        switch (req3) {
            case 1->{
                System.out.println("Sellers\n");
                for (Seller seller : sellermanager.getSellers()) {
                    System.out.println(seller.getName() + " " + seller.getLastname() + " "
                            + seller.getBalancewallet());
                }
            }
            case 2->edit(sellermanager);
            case 3->remove(sellermanager);
            case 4->System.out.println("Back");
            default->{
                System.out.println("Invalid number!!!!!!!!");
            }
        }
        System.out.println("Sellers:");
        for (Seller seller : sellermanager.getSellers()) {
            System.out.println(seller.getName() + " " + seller.getLastname());
        }
    }

    public void edit(Sellermanager sellermanager) {
        System.out.println("Enter idnumber: ");
        String sellerid = scanner.next();
        for (Seller seller : sellermanager.getSellers()) {
            if (sellerid.equals(seller.getIdnumber())) {
                System.out.println("Name: " + seller.getName() + " " + "idnumber: "
                        + seller.getIdnumber() + " Password: " + seller.getPassword());
                System.out.println("Enter new password: ");
                String newpass1 = scanner.next();
                if (check.passwordChecker(newpass1)) {
                    seller.setPassword(newpass1);
                    break;
                } else {
                    System.out.println("Invalid format for email or password");
                }
            }
            System.out.println("Invalid idnumber!!!!!");
        }
    }

    public void remove(Sellermanager sellermanager) {
        System.out.println("Enter idnumber: ");
        String sellerid1 = scanner.next();
        for (Seller seller : sellermanager.getSellers()) {
            if (sellerid1.equals(seller.getIdnumber())) {
                System.out.println(seller.getName() + " Remove Successfully");
                sellermanager.getSellers().remove(seller);
                break;
                // هر جایی که لیست کاربران باشه باید حذف بشه
            }
        }
        System.out.println("Invalid idnumber!!!!!");
    }
}
