package ir.ac.kntu;

public class Mobileadder {

    private static Mobile newMobile = new Mobile();

    public static void addMobile1(String name, String brand, String hard, String ram) {
        // Book books=new Book();
        newMobile.setName(name);
        newMobile.setBrand(brand);
        newMobile.setHard(hard);
        newMobile.setRam(ram);
    }

    public static void addMobile2(String frontcamera, String backcamera, String network, int stock) {
        // Book books=new Book();
        newMobile.setFrontcamera(frontcamera);
        newMobile.setBackcamera(backcamera);
        newMobile.setNetwork(network);
        newMobile.setStock(stock);
    }

    public static void addMobile3(int cost) {
        // Book books=new Book();
        newMobile.setCost(cost);
        newMobile.addmobile(newMobile);

    }
}
