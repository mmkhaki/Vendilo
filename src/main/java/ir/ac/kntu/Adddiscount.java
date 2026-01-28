package ir.ac.kntu;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Adddiscount {
    private Scanner scanner = new Scanner(System.in);
    private List<Discount> alldiscounts = new ArrayList<>();

    public void addPublicDiscount() {
        System.out.println("Add discount\n");
        System.out.println("Enter code:");
        String discode = scanner.next();
        System.out.println("Enter type(1or2):");
        int distype = scanner.nextInt();
        System.out.println("Enter percent(without%):");
        double dispercent = scanner.nextDouble();
        System.out.println("Enter number:");
        int disnumber = scanner.nextInt();
        if (!User.getUsers().isEmpty()) {
            for (User user : User.getUsers()) {
                Message message = new Message();
                LocalDate todaydate = LocalDate.now();
                message.setDate(todaydate);
                message.setMessage("Admin set a public discount");
                message.setTopic("discount");
                message.setUser(user);
                user.addMessage(message);
            }
        }
        addDiscount(discode, distype, dispercent, disnumber);
    }

    public void addDiscount(String code, int type, double percent, int number) {
        Discount newdiscount = new Discount();
        newdiscount.setCode(code);
        newdiscount.setType(type);
        newdiscount.setPercent(percent);
        newdiscount.setNumber(number);
        alldiscounts.add(newdiscount);
        if (!User.getUsers().isEmpty()) {
            for (User user : User.getUsers()) {
                user.addDiscount(newdiscount);
            }
        }
    }
}
