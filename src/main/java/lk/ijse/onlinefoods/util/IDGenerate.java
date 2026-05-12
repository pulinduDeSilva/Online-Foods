package lk.ijse.onlinefoods.util;

public class IDGenerate {
    public static String userId() {
        return "U-" + (int)(Math.random() * 9000 + 1000);
    }

}
