/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main_ridejava;

/**
 *
 * @author TSHEDZA
 */
class Node {
    RideRequest rideRequest;
    Node next;

    public Node(RideRequest rideRequest) {
        this.rideRequest = rideRequest;
        this.next = null;
    }
}

