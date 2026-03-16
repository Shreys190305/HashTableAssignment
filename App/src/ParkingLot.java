import java.util.*;

public class ParkingLot {
    private String[] spots;

    public ParkingLot(int size) {
        spots = new String[size];
    }

    public int parkVehicle(String licensePlate) {
        int idx = Math.abs(licensePlate.hashCode()) % spots.length;
        int probes = 0;
        while (spots[idx] != null) {
            idx = (idx + 1) % spots.length;
            probes++;
        }
        spots[idx] = licensePlate;
        System.out.println("Assigned spot #" + idx + " (" + probes + " probes)");
        return idx;
    }

    public void exitVehicle(String licensePlate) {
        for (int i = 0; i < spots.length; i++) {
            if (licensePlate.equals(spots[i])) {
                spots[i] = null;
                System.out.println("Spot #" + i + " freed");
                return;
            }
        }
        System.out.println("Vehicle not found");
    }

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(5);
        lot.parkVehicle("ABC-123");
        lot.parkVehicle("XYZ-999");
        lot.exitVehicle("ABC-123");
    }
}