package cs2261Project2;

import java.awt.Dimension;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a vehicle with attributes such as license plate number,
 * vehicle type, size dimensions, and timestamps for parking entry and exit.
 */
public class Vehicle {
    private String licensePlateNumber;
    private String vehicleType;
    private Dimension sizeDimensions;
    private LocalDateTime entryTimestamp;
    private LocalDateTime exitTimestamp;

    /**
     * Constructs a Vehicle with the specified license plate number, vehicle type,
     * and size dimensions. Initializes the entry timestamp to the current time.
     *
     * @param licensePlateNumber The license plate number of the vehicle.
     * @param vehicleType        The type of the vehicle (e.g., "standard", "compact").
     * @param dimension          The dimensions of the vehicle.
     */
    public Vehicle(String licensePlateNumber, String vehicleType, Dimension dimension) {
        this.licensePlateNumber = licensePlateNumber;
        this.vehicleType = vehicleType;
        this.sizeDimensions = dimension;
        this.entryTimestamp = LocalDateTime.now();
        this.exitTimestamp = null; // Exit timestamp is initially not set
    }

    /**
     * Gets the license plate number of the vehicle.
     *
     * @return The license plate number.
     */
    public String getLicensePlateNumber() {
        return licensePlateNumber;
    }

    /**
     * Gets the type of the vehicle.
     *
     * @return The vehicle type.
     */
    public String getVehicleType() {
        return vehicleType;
    }

    /**
     * Gets the size dimensions of the vehicle.
     *
     * @return The size dimensions.
     */
    public Dimension getSizeDimensions() {
        return sizeDimensions;
    }

    /**
     * Gets the entry timestamp of the vehicle.
     *
     * @return The entry timestamp.
     */
    public LocalDateTime getEntryTimestamp() {
        return entryTimestamp;
    }

    /**
     * Gets the exit timestamp of the vehicle.
     *
     * @return The exit timestamp, or null if not set.
     */
    public LocalDateTime getExitTimestamp() {
        return exitTimestamp;
    }

    /**
     * Sets the exit timestamp of the vehicle.
     *
     * @param exitTimestamp The exit timestamp to set.
     */
    public void setExitTimestamp(LocalDateTime exitTimestamp) {
        this.exitTimestamp = exitTimestamp;
    }

    /**
     * Calculates the duration the vehicle has been parked.
     *
     * @return The duration between entry and exit timestamps, or from entry to now if exit is not set.
     */
    public Duration calculateParkingDuration() {
        // If exitTimestamp is not set, calculate duration from entryTimestamp to current time
        // Calculate duration from entryTimestamp to exitTimestamp
        return Duration.between(entryTimestamp, Objects.requireNonNullElseGet(exitTimestamp, LocalDateTime::now));
    }
}