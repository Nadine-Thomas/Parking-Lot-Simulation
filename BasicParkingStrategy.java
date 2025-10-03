package cs2261Project2;

import java.time.Duration;
import java.util.List;

/**
 * BasicParkingStrategy provides a straightforward implementation of parking strategy.
 * It manages parking spaces by finding available spaces, optimizing parking, and handling
 * reservations and occupancy.
 */
public class BasicParkingStrategy extends ParkingStrategy {
    private List<ParkingSpace> parkingSpaces;

    /**
     * Constructs a BasicParkingStrategy with a list of parking spaces.
     *
     * @param parkingSpaces List of parking spaces managed by this strategy.
     */
    public BasicParkingStrategy(List<ParkingSpace> parkingSpaces) {
        this.parkingSpaces = parkingSpaces;
    }

    /**
     * Finds an available parking space that is neither occupied nor reserved.
     *
     * @return The first available parking space, or null if none are available.
     */
    @Override
    public ParkingSpace findAvailableParking() {
        for (ParkingSpace space : parkingSpaces) {
            if (!space.isOccupied() && !space.isReserved()) {
                return space;
            }
        }
        return null;
    }

    /**
     * Prints a message indicating that parking optimization is complete.
     */
    @Override
    public void optimizeParking() {
        System.out.println("Parking is optimized");
    }

    /**
     * Reserves a specified parking space for a given duration.
     *
     * @param space    The parking space to be reserved.
     * @param duration The duration for which the space is to be reserved.
     */
    public void reserveParkingSpace(ParkingSpace space, Duration duration) {
        space.reserveSpace(duration);
    }

    /**
     * Marks a specified parking space as occupied.
     *
     * @param space The parking space to be marked as occupied.
     */
    public void markParkingSpaceOccupied(ParkingSpace space) {
        space.setOccupied(true);
    }

    /**
     * Marks a specified parking space as vacant and cancels any existing reservation.
     *
     * @param space The parking space to be marked as vacant.
     */
    public void markParkingSpaceVacant(ParkingSpace space) {
        space.setOccupied(false);
        space.cancelReservation();
    }

    /**
     * Prints a message indicating that parking is full.
     */
    public void notifyParkingFull() {
        System.out.println("Parking is full.");
    }

    /**
     * Prints a message indicating that a parking space is available.
     */
    public void notifyParkingAvailable() {
        System.out.println("Parking space available.");
    }

    /**
     * Makes a decision to allocate a parking space. It marks the space as occupied if available,
     * otherwise notifies that parking is full.
     */
    public void makeParkingDecision() {
        ParkingSpace space = findAvailableParking();
        if (space != null) {
            markParkingSpaceOccupied(space);
            System.out.println("Parking space allocated: " + space.getId());
        } else {
            notifyParkingFull();
        }
    }

    /**
     * Simulates handling parking requests by making a parking decision.
     */
    public void handleParkingRequests() {
        makeParkingDecision();
    }

    /**
     * Provides a summary of the parking space occupancy status.
     *
     * @return A string indicating the number of occupied and vacant parking spaces.
     */
    public String getOccupancyStatus() {
        int occupiedCount = 0;
        for (ParkingSpace space : parkingSpaces) {
            if (space.isOccupied()) {
                occupiedCount++;
            }
        }
        return "Occupied: " + occupiedCount + ", Vacant: " + (parkingSpaces.size() - occupiedCount);
    }

    /**
     * Simulates integration with a sensor system.
     *
     * @param sensorSystem The parking sensor system to integrate with.
     */
    public void integrateWithSensorSystem(ParkingSensor sensorSystem) {
        System.out.println("Integrated with sensor system");
    }
}