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
public class ReverseOrder {
    public static void displayRides(RideRequest[] arr, int x) {
        if (x < 0) {
            return;
        }
        arr[x].display();
        displayRides(arr, x - 1);
    }
}
