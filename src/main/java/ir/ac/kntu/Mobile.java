package ir.ac.kntu;

import java.util.ArrayList;
import java.util.List;

public class Mobile extends Digitalproduct {
    private String frontcamera;
    private String backcamera;
    private String network;
    private static List<Mobile> allmobiles = new ArrayList<>();

    public static void addmobile(Mobile mobile) {
        allmobiles.add(mobile);
    }

    public List<Mobile> getAllmobiles() {
        return allmobiles;
    }

    public void setAllmobiles(List<Mobile> allmobiles) {
        this.allmobiles = allmobiles;
    }

    public String getFrontcamera() {
        return frontcamera;
    }

    public void setFrontcamera(String frontcamera) {
        this.frontcamera = frontcamera;
    }

    public String getBackcamera() {
        return backcamera;
    }

    public void setBackcamera(String backcamera) {
        this.backcamera = backcamera;
    }

    public String getNetwork() {
        return network;
    }

    public void setNetwork(String network) {
        this.network = network;
    }

}
