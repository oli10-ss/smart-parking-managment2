package org.smartparkingmanagment;

public class ParkingSpot {
    private int spotNumber;
    private String spotType;
    private boolean isAvailable;
    private String vehiclePlate;
    private String entryTime;

    public ParkingSpot(int spotNumber, String spotType) {
        this.spotNumber = spotNumber;
        this.spotType = spotType;
        this.isAvailable = true;
        this.vehiclePlate = "";
        this.entryTime = "";
    }

    public int getSpotNumber() {
        return spotNumber;
    }

    public String getSpotType() {
        return spotType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

    public String getEntryTime() {
        return entryTime;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setVehiclePlate(String plate) {
        vehiclePlate = plate;
    }

    public void setEntryTime(String time) {
        entryTime = time;
    }

    public void park(String plate, String time) {
        vehiclePlate = plate;
        entryTime = time;
        isAvailable = false;
    }

    public void release() {
        vehiclePlate = "";
        entryTime = "";
        isAvailable = true;
    }

    public void display() {
        System.out.print("Vendi " + spotNumber + " (" + spotType + "): ");
        System.out.println(isAvailable ? "I lirë" : "I zënë nga " + vehiclePlate);
    }
}