package org.ui.utilities;
import java.util.Random;

public class helpfullUtilites {
    private static final Random RANDOM = new Random();


    public double returnStringAsDouble(String str){
        return Double.parseDouble(str.replaceAll("[^0-9.]",""));
    }

    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";


    public static String generateRandomString(int length) {
        StringBuilder result = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(CHARACTERS.length());
            result.append(CHARACTERS.charAt(index));
        }

        return result.toString();
    }

}
