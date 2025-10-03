package cs2261Project2;

import java.util.ArrayList;
import java.util.List;

/**
 * ParkingLot represents a parking lot with various parking spaces, entrance
 * and exit points, and operational hours.
 */
public class ParkingLot {
    private int totalSpaces;
    private List<ParkingSpace> parkingSpaces;
    private String operationalHours;
    private List<Coordinates> entrancePoints;
    private List<Coordinates> exitPoints;

    /**
     * Constructs a ParkingLot with specified numbers of standard, compact,
     * and disabled-accessible parking spaces.
     *
     * @param totalStandard         The number of standard parking spaces.
     * @param totalCompact          The number of compact parking spaces.
     * @param totalDisabledAccessible The number of disabled-accessible parking spaces.
     */
    public ParkingLot(int totalStandard, int totalCompact, int totalDisabledAccessible) {
        this.totalSpaces = totalStandard + totalCompact + totalDisabledAccessible;
        this.parkingSpaces = new ArrayList<>();
        for (int i = 1; i <= totalStandard; i++) {
            parkingSpaces.add(new ParkingSpace(i, "standard"));
        }
        for (int i = totalStandard + 1; i <= totalStandard + totalCompact; i++) {
            parkingSpaces.add(new ParkingSpace(i, "compact"));
        }
        for (int i = totalStandard + totalCompact + 1; i <= totalSpaces; i++) {
            parkingSpaces.add(new ParkingSpace(i, "disabled-accessible"));
        }
        this.operationalHours = "00:00 - 23:59"; // Default hours, change as needed
        this.entrancePoints = new ArrayList<>();
        this.exitPoints = new ArrayList<>();
    }

    /**
     * Default constructor for ParkingLot.
     */
    public ParkingLot() {
        // Default constructor
    }

    /**
     * Returns the total number of parking spaces in the lot.
     *
     * @return The total number of parking spaces.
     */
    public int getTotalSpaces() {
        return totalSpaces;
    }

    /**
     * Returns the list of all parking spaces in the lot.
     *
     * @return The list of parking spaces.
     */
    public List<ParkingSpace> getParkingSpaces() {
        return parkingSpaces;
    }

    /**
     * Returns the number of available parking spaces of a specified size.
     *
     * @param size The size of the parking spaces (e.g., "standard", "compact", "disabled-accessible").
     * @return The number of available parking spaces of the specified size.
     */
    public int getAvailableSpaces(String size) {
        int availableSpaces = 0;
        for (ParkingSpace space : parkingSpaces) {
            if (!space.isOccupied() && !space.isReserved() && space.getSize().equals(size)) {
                availableSpaces++;
            }
        }
        return availableSpaces;
    }

    /**
     * Returns the operational hours of the parking lot.
     *
     * @return The operational hours.
     */
    public String getOperationalHours() {
        return operationalHours;
    }

    /**
     * Returns the list of entrance points for the parking lot.
     *
     * @return The list of entrance points.
     */
    public List<Coordinates> getEntrancePoints() {
        return entrancePoints;
    }

    /**
     * Returns the list of exit points for the parking lot.
     *
     * @return The list of exit points.
     */
    public List<Coordinates> getExitPoints() {
        return exitPoints;
    }

    /**
     * Updates the number of available parking spaces by adding or removing spaces.
     *
     * @param change The number of spaces to add (positive) or remove (negative).
     */
    public void updateAvailableSpaces(int change) {
        totalSpaces += change;
        if (change > 0) {
            // Add new parking spaces if spaces are increased
            for (int i = 0; i < change; i++) {
                parkingSpaces.add(new ParkingSpace(totalSpaces - i, "standard"));
            }
        } else if (change < 0) {
            // Remove parking spaces if spaces are decreased
            for (int i = 0; i < -change && !parkingSpaces.isEmpty(); i++) {
                parkingSpaces.removeLast();
            }
        }
    }

    /**
     * Checks if there are any available parking spaces of any type.
     *
     * @return True if there are available spaces, false otherwise.
     */
    public boolean checkSpaceAvailability() {
        return getAvailableSpaces("standard") > 0 || getAvailableSpaces("compact") > 0 || getAvailableSpaces("disabled-accessible") > 0;
    }

    /**
     * Returns an available parking space of the specified type.
     *
     * @param sizeType The type of parking space (e.g., "standard", "compact", "disabled-accessible").
     * @return An available parking space of the specified type, or null if none are available.
     */
    public ParkingSpace getAvailableSpace(String sizeType) {
        for (ParkingSpace space : parkingSpaces) {
            if (!space.isOccupied() && !space.isReserved() && (sizeType.isEmpty() || space.getSize().equals(sizeType))) {
                return space;
            }
        }
        return null; // No available space found
    }
}