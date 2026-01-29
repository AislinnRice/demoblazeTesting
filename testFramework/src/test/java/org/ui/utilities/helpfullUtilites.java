package org.ui.utilities;

public class helpfullUtilites {

    public double returnStringAsDouble(String str){
        return Double.parseDouble(str.replaceAll("[^0-9.]",""));
    }
}
