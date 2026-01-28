package ir.ac.kntu;

import java.util.ArrayList;
import java.security.SecureRandom;
import java.util.List;

public class Sellermanager {

    private static List<Seller> sellers = new ArrayList<>();
    private static Seller seller = new Seller();

    public static List<Seller> getSellers() {
        return sellers;
    }

    public static void setSellers(List<Seller> sellers) {
        Sellermanager.sellers = sellers;
    }

    public static void signup1(String name, String lastname, String title, String idnumber) {
        seller.setName(name);
        seller.setLastname(lastname);
        seller.setTitle(title);
        seller.setIdnumber(idnumber);
    }

    public static void signup2(String phonenumber, String password, String city) {
        seller.setPhonenumber(phonenumber);
        seller.setPassword(password);
        seller.setCity(city);
        seller.setCode(codemaker(seller)); // حواست به این باشه
        sellers.add(seller);
        System.out.println("\nWellcome "+sellers.get(0).getName());
        System.out.println("Your code:"+" "+sellers.get(0).getCode()+"\n Your Panel will prepare soon");
    }

    public static Seller login(String password, String code) {
        for (Seller seller : sellers) {
            if (seller.getPassword().equals(password) && seller.getCode().equals(code)) {
                return seller;
            }
        }
        return null;
    }

    public static String codemaker(Seller seller) {
        String character = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        int lenghth = 6;
        SecureRandom random = new SecureRandom();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < lenghth; i++) {
            int index = random.nextInt(character.length());
            text.append(character.charAt(index));
        }
        return text.toString();
    }
}