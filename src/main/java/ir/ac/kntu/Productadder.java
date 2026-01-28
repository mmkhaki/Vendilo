package ir.ac.kntu;

import java.util.Scanner;

public class Productadder {
    private Scanner scanner = new Scanner(System.in);

    public void addbook() {
        System.out.println("\nPlease fill the fields");
        System.out.println("Name:");
        String name = scanner.next();
        System.out.println("Author:");
        String author = scanner.next();
        System.out.println("Pages:");
        String pages = scanner.next();
        System.out.println("Genre:");
        String genre = scanner.next();
        System.out.println("Ages:");
        String ages = scanner.next();
        System.out.println("ISBN:");
        String isbn = scanner.next();
        System.out.println("Stock:");
        int stock = scanner.nextInt();
        System.out.println("Price:");
        int price = scanner.nextInt();
        Bookadder.addBook1(name, author, pages, genre);
        Bookadder.addBook2(ages, isbn, stock, price);
    }

    public void addmobile() {
        System.out.println("\nPlease fill the fields");
        System.out.println("Name:");
        String name = scanner.next();
        System.out.println("Brand:");
        String brand = scanner.next();
        System.out.println("Hard:");
        String hard = scanner.next();
        System.out.println("Ram:");
        String ram = scanner.next();
        System.out.println("Fcamera:");
        String fcamera = scanner.next();
        System.out.println("Bcamera:");
        String bcamera = scanner.next();
        System.out.println("Network:");
        String network = scanner.next();
        System.out.println("Stock:");
        int stock = scanner.nextInt();
        System.out.println("Price:");
        int price = scanner.nextInt();
        Mobileadder.addMobile1(name, brand, hard, ram);
        Mobileadder.addMobile2(fcamera, bcamera, network, stock);
        Mobileadder.addMobile3(price);
    }

    public void addlaptop() {
        System.out.println("\nPlease fill the fields");
        System.out.println("Name:");
        String name = scanner.next();
        System.out.println("Brand:");
        String brand = scanner.next();
        System.out.println("Hard:");
        String hard = scanner.next();
        System.out.println("Ram:");
        String ram = scanner.next();
        System.out.println("Graphic:");
        String graphic = scanner.next();
        System.out.println("Bluetooth:");
        String bluetooth = scanner.next();
        System.out.println("Webcam:");
        String webcam = scanner.next();
        System.out.println("Stock:");
        int stock = scanner.nextInt();
        System.out.println("Price:");
        int price = scanner.nextInt();
        Laptopadder.addLaptop1(name, brand, hard, ram);
        Laptopadder.addLaptop2(graphic, bluetooth, webcam, stock);
        Laptopadder.addLaptop3(price);
    }

    // Product adder
}
