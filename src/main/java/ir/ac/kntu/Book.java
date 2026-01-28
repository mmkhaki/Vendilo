package ir.ac.kntu;

import java.util.ArrayList;
import java.util.List;

public class Book extends Product {
    private String type = "Book";
    private String author;
    private String pages;
    private String genre;
    private String ages;
    private String isbn;
    private int stock;
    private int cost;

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    private static List<Book> allbooks = new ArrayList<>();

    public static void addbook(Book book) {
        allbooks.add(book);
    }

    public List<Book> getAllbooks() {
        return allbooks;
    }

    public void setAllbooks(List<Book> allbooks) {
        this.allbooks = allbooks;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPages() {
        return pages;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getAges() {
        return ages;
    }

    public void setAges(String ages) {
        this.ages = ages;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

}
