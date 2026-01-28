package ir.ac.kntu;

import java.util.ArrayList;
import java.util.List;

public class Showbooks {
    private List<Book> books = new ArrayList<>();

    public Showbooks(List<Book> books) {
        this.books = books;
    }

    public void show() {
        System.out.println("Books");
        int counter = 1;
        for (Book book : books) {
            System.out.println(
                    counter + ". " + book.getName() + " Author: " + book.getAuthor() + " Cost: " + book.getCost());
            counter++;
        }
    }

    public void showvendilo() {
        System.out.println("Books");
        int counter = 1;
        for (Book book : books) {
            System.out.println(counter + ". " + book.getName() + " Author: " + book.getAuthor() + " Cost: "
                    + (float) (book.getCost()) * 0.95);
            counter++;
        }
    }
}
