package ir.ac.kntu;

import java.util.ArrayList;
import java.util.List;

public class Supportmanager {
    private static List<Support> supports = new ArrayList<>();

    public static List<Support> getSupports() {
        return supports;
    }

    public static void addSupport(Support support) {
        supports.add(support);
    }

    public static void removeSupport(Support support) {
        supports.remove(support);
    }

}
