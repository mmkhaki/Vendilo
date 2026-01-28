package ir.ac.kntu;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Usercart {
    private Scanner scanner = new Scanner(System.in);
    private int price;
    private int shipingprice;
    private int finalprice;
    private User user;
    private List<Laptop> laptops = new ArrayList<>();
    private List<Book> books = new ArrayList<>();
    private List<Mobile> mobiles = new ArrayList<>();
    private Address address = null;
    private Laptop targeLaptop = new Laptop();
    private Book targetBook = new Book();
    private Mobile targetmobile = new Mobile();
    // private DateTimeFormatter dateTimeFormatter =
    // DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Usercart(User user) {
        this.user = user;
        // this.proccessing();
    }

    public void showcart() {
        // Usersearch usersearch=new Usersearch(this);// شک دارم
        showDetailCart();
        int choice = scanner.nextInt();
        scanner.nextLine();
        LocalDateTime date = LocalDateTime.now();
        switch (choice) {
            case 1:
                case1Info(date);
                break;
            case 2:
                System.out.println("\nDelete Item");
                deletecart();
                break;
            case 3:
                System.out.println("Back");
                break;
            default:
                System.out.println("invalid choice");
        }
    }

    private void case1Info(LocalDateTime date) {
        if (user.getAddresses() == null || user.getAddresses().isEmpty()) {
            System.out.println("No addresses available. Please add one first.");
            return;
        }
        // i delete click next
        System.out.println("Add to order\nSelect your address");
        for (Address address1 : user.getAddresses()) {
            System.out.println(address1.getTitle() + " " + address1.getState() + "\n1.choose\t2.click next");
            int req2 = scanner.nextInt();
            switch (req2) {
                case 1 -> address = address1;
                default -> System.out.println("Invalid Number");
            }
        }
        // proccessing(user); // chatGpt IMPORTANT
        System.out.println("Price:" + finalprice);
        if (finalprice <= user.getBalancewallet()) {
            System.out.println("Do you have discountcode?(1.yes 2.no)");
            int req1 = scanner.nextInt();
            switch (req1) {
                case 1 -> case1Case1info(date);
                case 2 -> addToOrder(date);
                default -> System.out.println("Invalid number!!!!!!!");
            }

        } else {
            System.out.println("You dont have money in your wallet please charge it your balance( "
                    + user.getBalancewallet() + " )");
        }
    }

    public void case1Case1info(LocalDateTime date) {
        System.out.println("Enter your code");
        String discountcode = scanner.next();
        scanner.nextLine();
        for (Discount discount : user.getDiscounts()) {
            if (discountcode.equals(discount.getCode()) && discount.getType() == 1) {
                case1Help(discount, date);
                // کامل شوددددددددددددددددددددددد
            } else if (discountcode.equals(discount.getCode()) && discount.getType() == 2) {
                if (discount.getNumber() > 0) {
                    if (finalprice >= (10) * discount.getPercent()) {
                        System.out.println(finalprice);
                        int newfinalprice = finalprice - (int) discount.getPercent();
                        finalprice = newfinalprice;
                        System.out.println(newfinalprice);
                        int newnumber1 = discount.getNumber() - 1;
                        discount.setNumber(newnumber1);
                        addToOrder(date);
                    } else {
                        System.out.println("Shop more to use this discount!!");
                    }
                }
                // کامل شوددددددددددددددددددددددد
            } else {
                System.out.println("Invalid Code!!!!!!!");
            }
        }
    }

    public void case1Help(Discount discount,LocalDateTime date) {
        if (discount.getNumber() > 0) {
            System.out.println(finalprice);
            int newfinalprice = (int) (finalprice * (1 - discount.getPercent() / 100.0));
            finalprice = newfinalprice;
            System.out.println(newfinalprice);
            int newnumber = discount.getNumber() - 1;
            discount.setNumber(newnumber);
            addToOrder(date);
        } else {
            System.out.println("Discount Expired");
        }
    }

    private void addToOrder(LocalDateTime date) {
        // Order order = new Order(user, date, laptops, mobiles, books, address);
        // user.addtoorder(order);
        // Support.addorder(order);
        int newbalance = user.getBalancewallet() - (finalprice);
        if (newbalance < 0) {
            System.out.println("you dont have enough money");
            return;
        } else {
            Order order = new Order(user, date, laptops, mobiles, books, address);
            user.addtoorder(order);
            Support.addorder(order);
            user.setBalancewallet(newbalance);
            System.out.println("Add Successfully");
            System.out.println("Price: " + price);
            System.out.println("Shiping price: " + shipingprice);
            System.out.println("Final price: " + finalprice);
            int prevtotal = user.getTotalshoping();
            user.setTotalshoping(finalprice + prevtotal);
            user.getCartLaptops().clear();
            user.getCartBooks().clear();
            user.getCartMobiles().clear();
        }

    }

    private void showDetailCart() {
        System.out.println("\nYour cart");
        for (Book book : books) {
            System.out.println(". " + book.getName() + " " + book.getCost());
        }
        for (Mobile mobile : mobiles) {
            System.out.println(". " + mobile.getName() + " " + mobile.getCost());
        }
        for (Laptop laptop : laptops) {
            System.out.println(". " + laptop.getName() + " " + laptop.getCost());
        }
        System.out.println(user.isIsinvendilo());
        if (user.isIsinvendilo()) {
            setShipingprice(0);
        } else {
            setShipingprice(200);
        }
        System.out.println("Price: " + price);
        System.out.println("Shiping Price: " + shipingprice);
        System.out.println("Final Price: " + finalprice);
        System.out.println("Select Item");
        System.out.println("1.Add to order\t2.delete item\t3.back");
    }

    public void proccessing(User user) {
        price = 0;
        laptops = new ArrayList<>(user.getCartLaptops());
        books = new ArrayList<>(user.getCartBooks());
        mobiles = new ArrayList<>(user.getCartMobiles());
        funchelp(user, laptops, mobiles, books); ////// change wuith daniii ******
        System.out.println("Proccessing ok");
        finalprice = price + shipingprice;
    }

    public void funchelp(User user, List<Laptop> laptops, List<Mobile> mobiles, List<Book> books) {
        if (user.isIsinvendilo()) {
            user.calculatevendiloplus();
            for (Book book : books) {
                price += book.getCost();
            }
            for (Mobile mobile : mobiles) {
                price += mobile.getCost();
            }
            for (Laptop laptop : laptops) {
                price += laptop.getCost();
            }
        } else {
            for (Book book : books) {
                price += book.getCost();
            }
            for (Mobile mobile : mobiles) {
                price += mobile.getCost();
            }
            for (Laptop laptop : laptops) {
                price += laptop.getCost();
            }
        }
    }

    public void laptopdelete(Laptop laptop) {
        laptops.remove(laptop);
    }

    public void mobiledelete(Mobile mobile) {
        mobiles.remove(mobile);
    }

    public void bookdelete(Book book) {
        books.remove(book);
    }

    public List<Laptop> getLaptops() {
        return laptops;
    }

    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    public List<Mobile> getMobiles() {
        return mobiles;
    }

    public void setMobiles(List<Mobile> mobiles) {
        this.mobiles = mobiles;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getShipingprice() {
        return shipingprice;
    }

    public void setShipingprice(int shipingprice) {
        this.shipingprice = shipingprice;
    }

    public int getFinalprice() {
        return finalprice;
    }

    public void setFinalprice(int finalprice) {
        this.finalprice = finalprice;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    private void deletecart() {
        String deletename = " ";
        do {
            System.out.println("\nTell me name of your product that you want to delete(0 for exit)");
            deletename = scanner.next();
            deletebook(deletename);
            deletelaptop(deletename);
            deletemobile(deletename);

            if (targeLaptop != null) {
                laptopdelete(targeLaptop);
                user.getCartLaptops().remove(targeLaptop);
                System.out.println(targeLaptop.getName() + " Delete Succesfully");
            }
            if (targetBook != null) {
                bookdelete(targetBook);
                user.getCartBooks().remove(targetBook);
                System.out.println(targetBook.getName() + " Delete Succesfully");
            }
            if (targetmobile != null) {
                mobiledelete(targetmobile);
                user.getCartMobiles().remove(targetmobile);
                System.out.println(targetmobile.getName() + " Delete Succesfully");
            }
        } while (!"0".equals(deletename));
    }

    private void deletebook(String deletename) {
        for (Book book2 : user.getCartBooks()) {
            if (book2.getName().equals(deletename)) {
                // bookdelete(book2);
                // user.getCartBooks().remove(book2);
                // System.out.println(book2.getName() + " Delete Succesfully");
                targetBook = book2;
            }

        }
    }

    private void deletemobile(String deletename) {
        for (Mobile mobile2 : user.getCartMobiles()) {
            if (mobile2.getName().equals(deletename)) {
                // mobiledelete(mobile2);
                // user.getCartMobiles().remove(mobile2);
                // System.out.println(mobile2.getName() + " Delete Succesfully");
                targetmobile = mobile2;
            }
        }
    }

    private void deletelaptop(String deletename) {
        for (Laptop laptop2 : user.getCartLaptops()) {
            if (laptop2.getName().equals(deletename)) {
                // laptopdelete(laptop2);
                // user.getCartLaptops().remove(laptop2);
                // System.out.println(laptop2.getName() + " Delete Succesfully");
                targeLaptop = laptop2;
            }
        }
    }
}
