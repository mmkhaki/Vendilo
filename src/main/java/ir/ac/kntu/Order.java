package ir.ac.kntu;

import java.util.List;
// import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Order {
    private LocalDateTime date;
    // private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private List<Laptop> laptoporder = new ArrayList<>();
    private List<Mobile> mobileorder = new ArrayList<>();
    private List<Book> bookporder = new ArrayList<>();
    private User user;
    private Address address;

    public Order(User user, LocalDateTime date, List<Laptop> laptoporder, List<Mobile> mobileorder,
            List<Book> bookporder, Address address) {
        this.user = user;
        this.date = date;
        this.bookporder = bookporder;
        this.mobileorder = mobileorder;
        this.laptoporder = laptoporder;
        this.address = address;
    }

    public void showOrder() {
        System.out.println("Details of your Order in " + date);
        Showlaptops showlaptops = new Showlaptops(laptoporder);
        Showmobiles showmobiles = new Showmobiles(mobileorder);
        Showbooks showbooks = new Showbooks(bookporder);
        showlaptops.show();
        showmobiles.show();
        showbooks.show();
        System.out.println(address.getTitle() + " " + address.getState());

    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public List<Laptop> getLaptoporder() {
        return laptoporder;
    }

    public void setLaptoporder(List<Laptop> laptoporder) {
        this.laptoporder = laptoporder;
    }

    public List<Mobile> getMobileorder() {
        return mobileorder;
    }

    public void setMobileorder(List<Mobile> mobileorder) {
        this.mobileorder = mobileorder;
    }

    public List<Book> getBookporder() {
        return bookporder;
    }

    public void setBookporder(List<Book> bookporder) {
        this.bookporder = bookporder;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

}
