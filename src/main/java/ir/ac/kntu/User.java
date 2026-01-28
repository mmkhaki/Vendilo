package ir.ac.kntu;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class User {
    private static List<User> users = new ArrayList<>();
    private static List<Address> addresses = new ArrayList<>();
    private List<Laptop> cartLaptops = new ArrayList<>(); //
    private List<Book> cartBooks = new ArrayList<>(); //
    private List<Mobile> cartMobiles = new ArrayList<>(); //
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String password;
    private Usercart usercart;
    private int balancewallet;
    private int totalshoping;
    private List<Order> orders = new ArrayList<>();
    private List<Request> requests = new ArrayList<>();
    private List<Discount> discounts = new ArrayList<>();
    private List<Message> messages = new ArrayList<>();
    private boolean isinvendilo = false;
    private int subscription = 0;
    private LocalDate rgvendate;
    private LocalDate exvendate;

    public void calculatevendiloplus() {
        for (Laptop laptop : cartLaptops) {
            int newprice = (laptop.getCost() * 95) / 100;
            laptop.setCost(newprice);
        }
        for (Mobile mobile : cartMobiles) {
            int newprice = (mobile.getCost() * 95) / 100;
            mobile.setCost(newprice);
        }
        for (Book book : cartBooks) {
            int newprice = (book.getCost() * 95) / 100;
            book.setCost(newprice);
        }
    }

    public LocalDate getRgvendate() {
        return rgvendate;
    }

    public void setRgvendate(LocalDate rgvendate) {
        this.rgvendate = rgvendate;
    }

    public LocalDate getExvendate() {
        return exvendate;
    }

    public void setExvendate(LocalDate exvendate) {
        this.exvendate = exvendate;
    }

    public int getSubscription() {
        return subscription;
    }

    public void setSubscription(int subscription) {
        this.subscription = subscription;
    }

    public boolean isIsinvendilo() {
        return isinvendilo;
    }

    public void setIsinvendilo(boolean isinvendilo) {
        this.isinvendilo = isinvendilo;
    }

    public int getTotalshoping() {
        return totalshoping;
    }

    public void setTotalshoping(int totalshoping) {
        this.totalshoping = totalshoping;
    }

    public void addDiscount(Discount discount) {
        discounts.add(discount);
    }

    public void addMessage(Message message) {
        messages.add(message);
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public List<Discount> getDiscounts() {
        return discounts;
    }

    public void setDiscounts(List<Discount> discounts) {
        this.discounts = discounts;
    }

    public List<Request> getRequests() {
        return requests;
    }

    public void setRequests(List<Request> requests) {
        this.requests = requests;
    }

    public List<Order> getOrder() {
        return orders;
    }

    public void setOrder(List<Order> order) {
        this.orders = order;
    }

    public void addtoorder(Order order1) {
        orders.add(order1);
    }

    public void chargewallet(int price) {
        balancewallet += price;
    }

    public int getBalancewallet() {
        return balancewallet;
    }

    public void setBalancewallet(int balancewallet) {
        this.balancewallet = balancewallet;
    }

    public void addbook(Book book) {
        cartBooks.add(book);
    }

    public void addlaptop(Laptop laptop) {
        cartLaptops.add(laptop);
    }

    public void addmobile(Mobile mobile) {
        cartMobiles.add(mobile);
    }

    public void deletebook(Book book) {
        cartBooks.remove(book);
    }

    public void deletelaptop(Laptop laptop) {
        cartLaptops.remove(laptop);
    }

    public void deletemobile(Mobile mobile) {
        cartMobiles.remove(mobile);
    }

    public List<Laptop> getCartLaptops() {
        return cartLaptops;
    }

    public void setCartLaptops(List<Laptop> cartLaptops) {
        this.cartLaptops = cartLaptops;
    }

    public List<Book> getCartBooks() {
        return cartBooks;
    }

    public void setCartBooks(List<Book> cartBooks) {
        this.cartBooks = cartBooks;
    }

    public List<Mobile> getCartMobiles() {
        return cartMobiles;
    }

    public void setCartMobiles(List<Mobile> cartMobiles) {
        this.cartMobiles = cartMobiles;
    }

    public static List<Address> getAddresses() {
        return addresses;
    }

    public static void setAddresses(List<Address> addresses) {
        User.addresses = addresses;
    }

    public Usercart getUsercart() {
        return usercart;
    }

    public void setUsercart(Usercart usercart) {
        this.usercart = usercart;
    }

    public static boolean checkUserExists(String email) {
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }

    public void addUser1(String firstName, String lastName, String email, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public void addUser2(String password) {
        this.password = password;
        users.add(this);
    }

    public static void addAddress(Address adresss) {
        addresses.add(adresss);
    }

    public static Address editAddress(String title) {
        for (Address address : addresses) {
            if (address.getTitle().equals(title)) {
                return address;
            }
        }
        System.out.println("We dont have address with title " + title);
        return null;
    }

    public static void showAddress() {
        int counter = 1;
        if (addresses.isEmpty()) {
            System.out.println("You have no address!!");
        } else {
            for (Address address1 : addresses) {
                System.out.println("Address" + counter + " " + address1.getTitle() + " " + address1.getCity() + " "
                        + address1.getState() + " "
                        + address1.getDescription());
            }
        }

    }

    public static boolean deleteAddress(String title) {
        if (addresses == null || addresses.isEmpty()) {
            System.out.println("No addresses available to delete.");
            return false;
        }

        boolean isRemoved = addresses.removeIf(address -> address != null && address.getTitle().equals(title));

        if (isRemoved) {
            System.out.println("Address with title '" + title + "' was successfully deleted.");
        } else {
            System.out.println("Address with title '" + title + "' not found!");
        }

        return isRemoved;
    }

    public void addUserRequest(String problemtext, String destext) {
        Request newRequest = new Request(this);
        newRequest.setProblem(problemtext);
        newRequest.setDescription(destext);
        Support.addrequest(newRequest);
        requests.add(newRequest);

    }

    public static User login(String email, String password) {
        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public static List<User> getUsers() {
        return users;
    }

    public static void setUsers(List<User> users) {
        User.users = users;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }
}