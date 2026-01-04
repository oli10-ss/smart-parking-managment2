package org.smartparkingmanagment;

public class Vehicle {
    private String licensePlate;
    private String vehicleType;
    private String ownerName;

    public Vehicle(String plate, String type, String owner) {
        licensePlate = plate;
        vehicleType = type;
        ownerName = owner;
    }

    public String getLicensePlate() { return licensePlate; }
    public String getVehicleType() { return vehicleType; }
    public String getOwnerName() { return ownerName; }

    public void display() {
        System.out.println("Targa: " + licensePlate);
        System.out.println("Lloji: " + vehicleType);
        System.out.println("Pronari: " + ownerName);
    }
}