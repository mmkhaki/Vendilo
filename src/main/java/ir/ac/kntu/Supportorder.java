package ir.ac.kntu;

import java.time.LocalDateTime;
import java.util.List;

public class Supportorder extends Order {
    // private Address address;

    public Supportorder(User user, LocalDateTime date, List<Laptop> laptoporder, List<Mobile> mobileorder,
            List<Book> bookporder, Address address) {
        super(user, date, laptoporder, mobileorder, bookporder, address);

    }
}
