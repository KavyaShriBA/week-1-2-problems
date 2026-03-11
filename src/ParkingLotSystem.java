import java.util.*;

class ParkingSpot {
    String plate;
    long entryTime;
}

public class ParkingLotSystem {

    private ParkingSpot[] table;
    private int size;

    public ParkingLotSystem(int capacity) {
        table = new ParkingSpot[capacity];
        size = capacity;
    }

    private int hash(String plate) {
        return Math.abs(plate.hashCode()) % size;
    }

    public void parkVehicle(String plate) {

        int index = hash(plate);
        int probes = 0;

        while (table[index] != null) {
            index = (index + 1) % size;
            probes++;
        }

        ParkingSpot spot = new ParkingSpot();
        spot.plate = plate;
        spot.entryTime = System.currentTimeMillis();

        table[index] = spot;

        System.out.println("Assigned spot #" + index +
                " (" + probes + " probes)");
    }

    public void exitVehicle(String plate) {

        int index = hash(plate);

        while (table[index] != null) {

            if (table[index].plate.equals(plate)) {

                long duration =
                        (System.currentTimeMillis()-table[index].entryTime)/60000;

                table[index] = null;

                System.out.println("Vehicle exited. Duration: "
                        + duration + " minutes");

                return;
            }

            index = (index + 1) % size;
        }
    }

    public static void main(String[] args) {

        ParkingLotSystem lot = new ParkingLotSystem(500);

        lot.parkVehicle("ABC1234");
        lot.parkVehicle("XYZ9999");

        lot.exitVehicle("ABC1234");
    }
}