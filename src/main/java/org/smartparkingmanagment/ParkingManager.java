package org.smartparkingmanagment;

import java.io.*;
import java.util.*;

public class ParkingManager {
    private Object[][] parkingData;
    private List<Vehicle> vehicles;
    private Scanner scanner;

    public ParkingManager(int spots) {
        parkingData = new Object[spots][8];
        vehicles = new ArrayList<>();
        scanner = new Scanner(System.in);
        setupParking();
    }

    private void setupParking() {
        for (int i = 0; i < parkingData.length; i++) {
            String type = "REGULAR";
            if (i < 2) type = "HANDICAPPED";
            if (i == parkingData.length-1) type = "ELECTRIC";

            ParkingSpot spot = new ParkingSpot(i+1, type);
            parkingData[i][0] = spot;
            parkingData[i][1] = true;
            parkingData[i][2] = "";
            parkingData[i][3] = "";
            parkingData[i][4] = "";
            parkingData[i][5] = 0;
            parkingData[i][6] = 0.0;
        }
    }

    public void menu() {
        while (true) {
            System.out.println("\n1. Shfaq parkimin");
            System.out.println("2. Regjistro automjet");
            System.out.println("3. Parko automjet");
            System.out.println("4. Lësho automjet");
            System.out.println("5. Shfaq statistikat");
            System.out.println("6. Dil");
            System.out.print("Zgjidh: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> showParking();
                case "2" -> register();
                case "3" -> park();
                case "4" -> release();
                case "5" -> stats();
                case "6" -> { return; }
                default -> System.out.println("Zgjedhje e gabuar");
            }
        }
    }

    private void showParking() {
        System.out.println("\nParking:");
        for (int i = 0; i < parkingData.length; i++) {
            ParkingSpot spot = (ParkingSpot) parkingData[i][0];
            spot.display();
        }
    }

    private void register() {
        System.out.print("Targa: ");
        String plate = scanner.nextLine().toUpperCase();
        System.out.print("Lloji: ");
        String type = scanner.nextLine();
        System.out.print("Pronari: ");
        String owner = scanner.nextLine();

        vehicles.add(new Vehicle(plate, type, owner));
        System.out.println("U regjistrua");
    }

    private void park() {
        System.out.print("Targa: ");
        String plate = scanner.nextLine().toUpperCase();

        if (!isRegistered(plate)) {
            System.out.println("Nuk eshte i regjistruar");
            return;
        }

        System.out.print("Koha hyrjes (HH:mm): ");
        String time = scanner.nextLine();

        for (int i = 0; i < parkingData.length; i++) {
            ParkingSpot spot = (ParkingSpot) parkingData[i][0];
            if (spot.isAvailable()) {
                spot.park(plate, time);
                parkingData[i][1] = false;
                parkingData[i][2] = plate;
                parkingData[i][3] = time;
                System.out.println("U parkua ne vendin " + spot.getSpotNumber());
                return;
            }
        }

        System.out.println("Nuk ka vende te lira");
    }

    private boolean isRegistered(String plate) {
        for (Vehicle v : vehicles) {
            if (v.getLicensePlate().equals(plate)) return true;
        }
        return false;
    }

    private void release() {
        System.out.print("Numri i vendit: ");
        int spotNum = Integer.parseInt(scanner.nextLine());

        int index = -1;
        for (int i = 0; i < parkingData.length; i++) {
            ParkingSpot spot = (ParkingSpot) parkingData[i][0];
            if (spot.getSpotNumber() == spotNum) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Vendi nuk ekziston");
            return;
        }

        ParkingSpot spot = (ParkingSpot) parkingData[index][0];
        if (spot.isAvailable()) {
            System.out.println("Vendi eshte i lire");
            return;
        }

        System.out.print("Koha daljes (HH:mm): ");
        String exitTime = scanner.nextLine();

        String entryTime = (String) parkingData[index][3];
        int minutes = calcTime(entryTime, exitTime);

        double payment = calcPayment(minutes);
        double fine = 0;

        if (minutes > 1440) {
            fine = (minutes - 1440) / 60 * 10;
            parkingData[index][6] = fine;
        }

        System.out.println("Pagesa: " + payment + "€");
        if (fine > 0) System.out.println("Gjobe: " + fine + "€");

        spot.release();
        parkingData[index][1] = true;
        parkingData[index][2] = "";
        parkingData[index][3] = "";
        parkingData[index][4] = exitTime;
        parkingData[index][5] = minutes;

        System.out.println("Vendi u leshua");
    }

    private int calcTime(String entry, String exit) {
        try {
            String[] e = entry.split(":");
            String[] x = exit.split(":");
            int h1 = Integer.parseInt(e[0]);
            int m1 = Integer.parseInt(e[1]);
            int h2 = Integer.parseInt(x[0]);
            int m2 = Integer.parseInt(x[1]);
            return (h2*60 + m2) - (h1*60 + m1);
        } catch (Exception e) {
            return 0;
        }
    }

    private double calcPayment(int minutes) {
        if (minutes <= 30) return 0;
        return Math.ceil((minutes-30)/60.0) * 2;
    }

    private void stats() {
        int free = 0;
        int taken = 0;
        double income = 0;

        for (int i = 0; i < parkingData.length; i++) {
            if ((boolean)parkingData[i][1]) free++;
            else taken++;

            int minutes = (int)parkingData[i][5];
            if (minutes > 30) income += calcPayment(minutes);
            income += (double)parkingData[i][6];
        }

        System.out.println("Vende te lira: " + free);
        System.out.println("Vende te zena: " + taken);
        System.out.println("Automjete: " + vehicles.size());
        System.out.println("Te ardhura: " + income + "€");
    }

    public void close() {
        scanner.close();
    }
}

