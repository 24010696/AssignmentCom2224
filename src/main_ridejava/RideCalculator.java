/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main_ridejava;

/**
 *
 * @author mufunwawanga
 */
public class RideCalculator {
        public static double calculateTotalFare(RideRequest[] arr, int post) {
        if (post < 0) {
            return 0;
        }
        return arr[post].getFare() + calculateTotalFare(arr, post - 1);
    }
}
