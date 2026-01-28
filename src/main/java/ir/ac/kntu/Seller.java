package ir.ac.kntu;

import java.util.ArrayList;
import java.util.List;

public class Seller {
    private String name;
    private String lastname;
    private String title;
    private String idnumber;
    private String phonenumber;
    private String password;
    private String city;
    private String code;
    private List<Laptop> laptops = new ArrayList<>();
    private List<Mobile> mobiles = new ArrayList<>();
    private List<Book> books = new ArrayList<>();
    private List<Message> messages=new ArrayList<>();
    private boolean accessibility = false;
    private int balancewallet=5400;
    private String supportmessage = "T1";
    private int allincome;

    public void addMessage(Message message){
        messages.add(message);
    }

    public List<Message> getMessages(){
        return messages;
    }

    public int getBalancewallet() {
        return balancewallet;
    }

    public void setBalancewallet(int balancewallet) {
        this.balancewallet = balancewallet;
    }

    public String getSupportmessage() {
        return supportmessage;
    }

    public void setSupportmessage(String supportmessage) {
        this.supportmessage = supportmessage;
    }

    public boolean isAccessibility() {
        return accessibility;
    }

    public void setAccessibility(boolean accessibility) {
        this.accessibility = accessibility;
    }

    public void addlaptop(Laptop laptop) {
        laptops.add(laptop);
    }

    public void addbook(Book book) {
        books.add(book);
    }

    public void addmobile(Mobile mobile) {
        mobiles.add(mobile);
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIdnumber() {
        return idnumber;
    }

    public void setIdnumber(String idnumber) {
        this.idnumber = idnumber;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getAllincome() {
        return allincome;
    }

    public void setAllincome(int allincome) {
        this.allincome = allincome;
    }
}
