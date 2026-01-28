package ir.ac.kntu;

import java.util.List;
import java.util.Scanner;

public class Productfield {
    // private Seller seller;
    private Scanner scanner = new Scanner(System.in);
    private Book allBook = new Book();
    private Mobile allMobile = new Mobile();
    private Laptop allLaptop = new Laptop();
    private List<Book> books = allBook.getAllbooks();
    private List<Laptop> laptops = allLaptop.getAlllaptops();
    private List<Mobile> mobiles = allMobile.getAllmobiles();
    private Productadder adder = new Productadder();

    private Showlaptops showlaptops = new Showlaptops(laptops);
    private Showbooks showbooks = new Showbooks(books);
    private Showmobiles showmobiles = new Showmobiles(mobiles);
    // public Productfield(Seller loggedInSeller) {
    // this.seller = loggedInSeller;
    // }
    //----in show menu----
    // List<Mobile> sellermobiles = seller.getMobiles();
    // List<Laptop> sellerlaptops = seller.getLaptops();
    // List<Book> sellerbooks = seller.getBooks();
    //--------------------
    public void showmenu() {
        boolean bool = true;
        while (bool) {
            System.out.println("1.Show Product \t 2.Add product\n 3.Back");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Show product\n");
                    showlaptops.show();
                    showbooks.show();
                    showmobiles.show();
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    bool = false;
                    break;
                default:
                    System.out.println("Invalid number try again");
            }
        }
    }

    private void addProduct() {
        System.out.println("Add product");
        System.out.println("\nWhich product do you want to add\n1.Book\t2.Mobile\t3.Laptop");
        int req = scanner.nextInt();
        switch (req) {
            case 1 -> adder.addbook();
            case 2 -> adder.addmobile();
            case 3 -> adder.addlaptop();
            default -> System.out.println("Invalid number");
        }
    }
}
