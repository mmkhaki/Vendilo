package ir.ac.kntu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Usersearch {
    private Book book = new Book();
    private Laptop laptop = new Laptop();
    private Mobile mobile = new Mobile();
    private List<Book> listbook = book.getAllbooks();
    private List<Laptop> listlaptop = laptop.getAlllaptops();
    private List<Mobile> listmobile = mobile.getAllmobiles();
    // -----
    private Map<String, Laptop> laptopByName = new HashMap<>();
    private Map<String, Mobile> mobileByName = new HashMap<>();
    private Map<String, Book> bookpByName = new HashMap<>();
    private List<Mobile> mobileresult = new ArrayList<>();
    private List<Laptop> laptopresult = new ArrayList<>();
    private List<Book> bookresult = new ArrayList<>();
    // -----
    // private Usercart usercart; // ارجاع به سبد خرید کاربر

    // سازنده با دریافت سبد خرید
    // public Usersearch(Usercart usercart) {
    // this.usercart = usercart;
    // }

    // Map<String, Laptop> LaptopByName = new HashMap<>();
    // Map<String, Mobile> MobileByName = new HashMap<>();
    // Map<String, Book> BookpByName = new HashMap<>();
    public void showproducts() {
        System.out.println("\n Products");
        //
        Showmobiles showmobiles = new Showmobiles(listmobile);
        Showlaptops showlaptops = new Showlaptops(listlaptop);
        Showbooks showbooks = new Showbooks(listbook);
        showmobiles.show();
        showbooks.show();
        showlaptops.show();

    }

    public void showproductsvendiloplus() {
        System.out.println("\n Products");
        //
        Showmobiles showmobiles = new Showmobiles(listmobile);
        Showlaptops showlaptops = new Showlaptops(listlaptop);
        Showbooks showbooks = new Showbooks(listbook);
        showmobiles.showvendilo();
        showbooks.showvendilo();
        showlaptops.showvendilo();
    }

    public void showselectproduct(String name) {
        for (Book book2 : listbook) {
            bookpByName.put(book2.getName(), book2);
            if (book2.getName().equals(name)) {
                bookresult.add(book2);
            }
        }
        for (Mobile mobile2 : listmobile) {
            mobileByName.put(mobile2.getName(), mobile2);
            if (mobile2.getName().equals(name)) {
                mobileresult.add(mobile2);
            }
        }
        for (Laptop laptop2 : listlaptop) {
            laptopByName.put(laptop2.getName(), laptop2);
            if (laptop2.getName().equals(name)) {
                laptopresult.add(laptop2);
            }
        }
        Showmobiles showmobiles = new Showmobiles(mobileresult);
        Showlaptops showlaptops = new Showlaptops(laptopresult);
        Showbooks showbooks = new Showbooks(bookresult);
        showmobiles.show();
        showlaptops.show();
        showbooks.show();

    }

    public void selectproduct(String name, User user) {
        show1(name, user);
        show2(name, user);
        show3(name, user);
    }

    private void show3(String name, User user) {
        for (Laptop laptop2 : listlaptop) {
            if (laptop2.getName().equals(name)) {
                if (laptop2.getStock() > 0) {
                    user.addlaptop(laptop2);
                    System.out.println(laptop2.getName() + " Add Succesfully");
                    int newstock2 = laptop2.getStock() - 1;
                    laptop2.setStock(newstock2);
                } else {
                    System.out.println("We dont Have it");
                }
            }
        }
    }

    private void show2(String name, User user) {
        for (Mobile mobile2 : listmobile) {
            if (mobile2.getName().equals(name)) {
                if (mobile2.getStock() > 0) {
                    user.addmobile(mobile2);
                    System.out.println(mobile2.getName() + " Add Succesfully");
                    int newstock1 = mobile2.getStock() - 1;
                    mobile2.setStock(newstock1);
                } else {
                    System.out.println("We dont Have it");
                }
            }
        }
    }

    private void show1(String name, User user) {
        for (Book book2 : listbook) {
            if (book2.getName().equals(name)) {
                if (book2.getStock() > 0) {
                    user.addbook(book2);
                    System.out.println(book2.getName() + " Add Succesfully");
                    int newstock = book2.getStock() - 1;
                    book2.setStock(newstock);
                } else {
                    System.out.println("We dont Have it");
                }
            }
        }
    }

    public void clean() {
        listlaptop.clear();
        listbook.clear();
        listmobile.clear();
    }

}
