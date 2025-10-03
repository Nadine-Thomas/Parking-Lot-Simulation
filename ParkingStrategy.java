package cs2261Project2;

/**
 * ParkingStrategy is an abstract class that defines the strategy for managing parking spaces.
 * Subclasses should implement the specific logic for finding available parking and optimizing parking.
 */
public abstract class ParkingStrategy {

    /**
     * Finds an available parking space based on the implemented strategy.
     *
     * @return A ParkingSpace object representing an available parking space, or null if no space is available.
     */
    public abstract ParkingSpace findAvailableParking();

    /**
     * Optimizes the parking allocation according to the strategy.
     * The implementation of this method should include logic to improve parking efficiency.
     */
    public abstract void optimizeParking();
}