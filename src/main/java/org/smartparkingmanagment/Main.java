package org.smartparkingmanagment;

public class Main {
    public static void main(String[] args) {
        ParkingManager pm = new ParkingManager(10);
        pm.menu();
        pm.close();
    }
}
