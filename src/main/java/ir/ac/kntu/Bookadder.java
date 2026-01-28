package ir.ac.kntu;

public class Bookadder /* extends Book */ {
    private static Book newBook = new Book();

    public static void addBook1(String name, String author, String pages, String genre) {
        newBook.setName(name);
        newBook.setAuthor(author);
        newBook.setPages(pages);
        newBook.setGenre(genre);
    }

    public static void addBook2(String ages, String isbn,int stock, int cost) {
        newBook.setAges(ages);
        newBook.setIsbn(isbn);
        newBook.setStock(stock);
        newBook.setCost(cost);
        newBook.addbook(newBook);

    }
}
