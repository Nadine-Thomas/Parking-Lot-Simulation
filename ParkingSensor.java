package cs2261Project2;

/**
 * ParkingSensor defines the interface for sensors used in the parking system.
 * It includes methods for detecting vehicles and obtaining the parking status.
 */
public interface ParkingSensor {

    /**
     * Detects whether a vehicle is present in the parking space.
     *
     * @return true if a vehicle is detected, false otherwise.
     */
    boolean detectVehicle();

    /**
     * Returns the current status of the parking space.
     *
     * @return A string representing the parking status, such as "Occupied" or "Vacant".
     */
    String getParkingStatus();
}