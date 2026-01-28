package ir.ac.kntu;

public class Laptopadder {
    private static Laptop newLaptop = new Laptop();

    public static void addLaptop1(String name, String brand, String hard, String ram) {
        // Book books=new Book();
        newLaptop.setName(name);
        newLaptop.setBrand(brand);
        newLaptop.setHard(hard);
        newLaptop.setRam(ram);

    }

    public static void addLaptop2(String graphic, String bluetooth,
            String webcam, int stock) {
        // Book books=new Book();
        newLaptop.setGraphic(graphic);
        newLaptop.setBluetooth(bluetooth);
        newLaptop.setWebcam(webcam);
        newLaptop.setStock(stock);

    }

    public static void addLaptop3(int cost) {
        // Book books=new Book();
        newLaptop.setCost(cost);
        newLaptop.addlaptop(newLaptop);

    }
}
