package ir.ac.kntu;

import java.util.ArrayList;
import java.util.List;

public class Showlaptops {
    private List<Laptop> laptops = new ArrayList<>();

    public Showlaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    public void show() {
        System.out.println("Laptops");
        int counter = 1;
        for (Laptop laptop : laptops) {
            System.out.println(
                    counter + ". " + laptop.getName() + " Brand: " + laptop.getBrand() + " Cost: " + laptop.getCost());
            counter++;
        }
    }

    public void showvendilo() {
        System.out.println("Laptops");
        int counter = 1;
        for (Laptop laptop : laptops) {
            System.out.println(counter + ". " + laptop.getName() + " Brand: " + laptop.getBrand() + " Cost: "
                    + (float) (laptop.getCost()) * 0.95);
            counter++;
        }
    }
}
