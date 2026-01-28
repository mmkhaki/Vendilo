package ir.ac.kntu;

import java.util.List;

public class Sellerproducts {
    private Seller seller = new Seller();

    public List<Laptop> laptops() {
        return seller.getLaptops();
    }

    public List<Mobile> mobiles() {
        return seller.getMobiles();
    }

    public List<Book> books() {
        return seller.getBooks();
    }
}
