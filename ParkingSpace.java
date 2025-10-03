package cs2261Project2;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * ParkingSpace represents a parking space in a parking lot, including its
 * size, reservation status, and current occupancy.
 */
public class ParkingSpace {
    private int id;
    private String size;
    private boolean isOccupied;
    private boolean isReserved;
    private LocalDateTime reservationExpiryTime;
    private Coordinates location;
    private Vehicle currentVehicle; // Vehicle currently parked in the space

    /**
     * Constructs a ParkingSpace with the specified id and size.
     *
     * @param id   The unique identifier for the parking space.
     * @param size The size of the parking space (e.g., "standard", "compact", "disabled-accessible").
     */
    public ParkingSpace(int id, String size) {
        this.id = id;
        this.size = size;
        this.isOccupied = false;
        this.isReserved = false;
        this.reservationExpiryTime = null;
        this.currentVehicle = null;
    }

    // Getters

    /**
     * Returns the unique identifier for the parking space.
     *
     * @return The id of the parking space.
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the size of the parking space.
     *
     * @return The size of the parking space.
     */
    public String getSize() {
        return size;
    }

    /**
     * Returns the location of the parking space.
     *
     * @return The coordinates representing the location of the parking space.
     */
    public Coordinates getLocation() {
        return location;
    }

    /**
     * Checks if the parking space is currently occupied.
     *
     * @return true if the space is occupied, false otherwise.
     */
    public boolean isOccupied() {
        return isOccupied;
    }

    /**
     * Checks if the parking space is currently reserved.
     *
     * @return true if the space is reserved, false otherwise.
     */
    public boolean isReserved() {
        return isReserved;
    }

    /**
     * Returns the vehicle currently parked in the space.
     *
     * @return The vehicle currently occupying the space, or null if none.
     */
    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    // Setters

    /**
     * Sets the location of the parking space.
     *
     * @param location The coordinates representing the location of the parking space.
     */
    public void setLocation(Coordinates location) {
        this.location = location;
    }

    /**
     * Sets the occupied status of the parking space.
     *
     * @param occupied true if the space should be marked as occupied, false otherwise.
     */
    public void setOccupied(boolean occupied) {
        this.isOccupied = occupied;
    }

    // Methods for reservation management

    /**
     * Reserves the parking space for a specified duration.
     *
     * @param duration The duration for which the space should be reserved.
     */
    public void reserveSpace(Duration duration) {
        this.isReserved = true;
        this.reservationExpiryTime = LocalDateTime.now().plus(duration);
    }

    /**
     * Cancels the reservation for the parking space.
     */
    public void cancelReservation() {
        this.isReserved = false;
        this.reservationExpiryTime = null;
    }

    /**
     * Checks if the reservation for the parking space has expired.
     *
     * @return true if the reservation has expired, false otherwise.
     */
    public boolean isReservationExpired() {
        return reservationExpiryTime != null && LocalDateTime.now().isAfter(reservationExpiryTime);
    }

    /**
     * Parks a vehicle in the parking space.
     *
     * @param vehicle The vehicle to be parked in the space.
     */
    public void parkVehicle(Vehicle vehicle) {
        this.currentVehicle = vehicle;
        this.isOccupied = true;
        this.isReserved = false; // Cancel the reservation when the space is occupied
        this.reservationExpiryTime = null; // Clear reservation expiry time
    }
}