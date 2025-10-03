package cs2261Project2;

/**
 * UltrasonicSensor simulates a parking sensor that uses ultrasonic technology
 * to detect the presence of vehicles based on distance measurements.
 */
public class UltrasonicSensor implements ParkingSensor {
    private boolean vehicleDetected;
    private int distanceThreshold; // Threshold distance to determine if a space is occupied
    private boolean powerStatus; // Indicates if the sensor is powered on
    private boolean interruptEnabled; // Indicates if interrupts are enabled for status changes

    /**
     * Constructs an UltrasonicSensor with the specified distance threshold.
     *
     * @param threshold The distance threshold for detecting vehicles.
     */
    public UltrasonicSensor(int threshold) {
        this.distanceThreshold = threshold;
        this.vehicleDetected = false;
        this.powerStatus = false;
        this.interruptEnabled = false;
    }

    /**
     * Sets up the sensor by initializing its state.
     */
    public void setup() {
        this.vehicleDetected = false;
    }

    /**
     * Simulates measuring the distance to the nearest object.
     *
     * @return The measured distance.
     */
    public int measureDistance() {
        // Simulate distance measurement
        return (int) (Math.random() * 100);
    }

    /**
     * Gets the distance threshold for vehicle detection.
     *
     * @return The distance threshold.
     */
    public int getDistanceThreshold() {
        return distanceThreshold;
    }

    /**
     * Determines if the parking space is occupied based on the distance measurement.
     *
     * @return True if the space is considered occupied; false otherwise.
     */
    public boolean isOccupied() {
        return measureDistance() < distanceThreshold;
    }

    /**
     * Determines if the parking space is vacant.
     *
     * @return True if the space is considered vacant; false otherwise.
     */
    public boolean isVacant() {
        return !isOccupied();
    }

    /**
     * Sets a new distance threshold for vehicle detection.
     *
     * @param threshold The new distance threshold.
     */
    public void setDistanceThreshold(int threshold) {
        this.distanceThreshold = threshold;
    }

    /**
     * Provides information about the sensor model and manufacturer.
     *
     * @return Sensor information as a string.
     */
    public String getSensorInfo() {
        return "Ultrasonic Sensor Model XYZ, Manufacturer ABC";
    }

    /**
     * Resets the sensor state.
     */
    public void reset() {
        vehicleDetected = false;
    }

    /**
     * Enables interrupt functionality for vehicle detection changes.
     */
    public void enableInterrupt() {
        this.interruptEnabled = true;
    }

    /**
     * Powers on the sensor.
     */
    public void powerOn() {
        powerStatus = true;
    }

    /**
     * Powers off the sensor.
     */
    public void powerOff() {
        powerStatus = false;
    }

    /**
     * Detects the presence of a vehicle by checking if the space is occupied.
     *
     * @return True if a vehicle is detected; false otherwise.
     */
    @Override
    public boolean detectVehicle() {
        boolean wasVehicleDetected = vehicleDetected;
        vehicleDetected = isOccupied();

        // If the vehicle detection state has changed and interrupts are enabled, print a message
        if (interruptEnabled && vehicleDetected != wasVehicleDetected) {
            System.out.println("Interrupt: Parking status changed to " + getParkingStatus());
        }

        return vehicleDetected;
    }

    /**
     * Provides the current parking status based on vehicle detection.
     *
     * @return "Occupied" if a vehicle is detected; "Vacant" otherwise.
     */
    @Override
    public String getParkingStatus() {
        return vehicleDetected ? "Occupied" : "Vacant";
    }
}