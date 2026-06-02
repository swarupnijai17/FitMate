/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fitmate.util;

/**
 *
 * @author BHARGAV NIJAI
 */
public class NumberUtils {
    public static double round(double value, int places) {
        double scale = Math.pow(10, places);
        return Math.round(value * scale) / scale;
    }

    public static double round0(double value) {
        return Math.round(value);
    }

    public static double round1(double value) {
        return round(value, 1);
    }
}
