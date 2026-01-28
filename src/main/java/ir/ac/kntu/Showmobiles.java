package ir.ac.kntu;

import java.util.ArrayList;
import java.util.List;

public class Showmobiles {
    private List<Mobile> mobiles = new ArrayList<>();

    public Showmobiles(List<Mobile> mobiles) {
        this.mobiles = mobiles;
    }

    public void show() {
        System.out.println("Mobiles");
        int counter = 1;
        for (Mobile mobile : mobiles) {
            System.out.println(
                    counter + ". " + mobile.getName() + " Brand: " + mobile.getBrand() + " Cost: " + mobile.getCost());
            counter++;
        }
    }

    public void showvendilo() {
        System.out.println("Mobiles");
        int counter = 1;
        for (Mobile mobile : mobiles) {
            System.out.println(counter + ". " + mobile.getName() + " Brand: " + mobile.getBrand() + " Cost: "
                    + (float) (mobile.getCost()) * 0.95);
            counter++;
        }
    }
}
