package ir.ac.kntu;

import java.util.ArrayList;
import java.util.List;

public class Laptop extends Digitalproduct {
    private String graphic;
    private String bluetooth;
    private String webcam;
    private static List<Laptop> alllaptops = new ArrayList<>();
    // private static List<Laptop> alllaptopsseller = new ArrayList<>();

    public static void addlaptop(Laptop laptop) {
        alllaptops.add(laptop);
    }

    public List<Laptop> getAlllaptops() {
        return alllaptops;
    }

    public void setAlllaptops(List<Laptop> alllaptops) {
        this.alllaptops = alllaptops;
    }

    public String getGraphic() {
        return graphic;
    }

    public void setGraphic(String graphic) {
        this.graphic = graphic;
    }

    public String getBluetooth() {
        return bluetooth;
    }

    public void setBluetooth(String bluetooth) {
        this.bluetooth = bluetooth;
    }

    public String getWebcam() {
        return webcam;
    }

    public void setWebcam(String webcam) {
        this.webcam = webcam;
    }

}
