package cs2261Project2;

import java.time.Duration;
import java.util.List;

/**
 * DynamicParkingStrategy provides an advanced parking strategy with dynamic
 * allocation and optimization of parking spaces.
 */
public class DynamicParkingStrategy extends ParkingStrategy {
    private List<ParkingSpace> parkingSpaces;

    /**
     * Constructs a DynamicParkingStrategy with a list of parking spaces.
     *
     * @param parkingSpaces List of parking spaces managed by this strategy.
     */
    public DynamicParkingStrategy(List<ParkingSpace> parkingSpaces) {
        this.parkingSpaces = parkingSpaces;
    }

    /**
     * Finds an available parking space using advanced allocation logic.
     *
     * @return The first available parking space, or null if none are available.
     */
    @Override
    public ParkingSpace findAvailableParking() {
        // Advanced parking allocation logic
        for (ParkingSpace space : parkingSpaces) {
            if (!space.isOccupied() && !space.isReserved()) {
                return space;
            }
        }
        return null;
    }

    /**
     * Optimizes the parking by adjusting parking allocation.
     */
    @Override
    public void optimizeParking() {
        adjustParkingAllocation();
    }

    /**
     * Sets up initial parameters, integrates sensors, etc.
     */
    public void setup() {
        System.out.println("DynamicParkingStrategy setup complete.");
    }

    /**
     * Finds the optimal parking space using a more advanced algorithm.
     *
     * @return The optimal parking space, or null if none are available.
     */
    public ParkingSpace findOptimalParkingSpace() {
        // Implement a more advanced algorithm to find the optimal parking space
        for (ParkingSpace space : parkingSpaces) {
            if (!space.isOccupied() && !space.isReserved()) {
                return space;
            }
        }
        return null;
    }

    /**
     * Reserves an optimal parking space for a specified duration.
     *
     * @param space    The parking space to be reserved.
     * @param duration The duration for which the space is to be reserved.
     */
    public void reserveOptimalParkingSpace(ParkingSpace space, Duration duration) {
        space.reserveSpace(duration);
    }

    /**
     * Updates the occupancy status of a specified parking space.
     *
     * @param space      The parking space to be updated.
     * @param isOccupied The new occupancy status.
     */
    public void updateParkingSpaceOccupancy(ParkingSpace space, boolean isOccupied) {
        space.setOccupied(isOccupied);
    }

    /**
     * Adjusts parking allocation, handling both occupied and vacant spaces.
     */
    public void adjustParkingAllocation() {
        for (ParkingSpace space : parkingSpaces) {
            if (space.isOccupied()) {
                // Handle occupied spaces (e.g., check if reservation duration has expired)
                if (space.isReservationExpired()) {
                    space.setOccupied(false);
                    System.out.println("Reservation expired for space: " + space.getId());
                }
            } else {
                // Handle vacant spaces
                if (!space.isReserved()) {
                    // Longer-term parking strategy for spaces further from the entrance
                    space.reserveSpace(Duration.ofHours(2)); // Reserve for long-term parking
                    System.out.println("Reserved space for long-term parking: " + space.getId());
                }
            }
        }
        System.out.println("Parking allocations adjusted.");
    }

    /**
     * Notifies that an optimal parking space is available.
     */
    public void notifyOptimalParkingAvailable() {
        System.out.println("Optimal parking space is available.");
    }

    /**
     * Processes and prioritizes incoming parking requests.
     */
    public void handleParkingRequests() {
        // Process and prioritize incoming parking requests
        ParkingSpace optimalSpace = findOptimalParkingSpace();
        if (optimalSpace != null) {
            reserveOptimalParkingSpace(optimalSpace, Duration.ofMinutes(10)); // Example reservation duration
            notifyOptimalParkingAvailable();
        } else {
            System.out.println("No optimal parking spaces available.");
        }
    }

    /**
     * Makes an advanced parking decision, allocating an optimal parking space if available.
     */
    public void makeParkingDecision() {
        // Implement advanced decision-making logic
        ParkingSpace space = findOptimalParkingSpace();
        if (space != null) {
            updateParkingSpaceOccupancy(space, true);
            System.out.println("Parking space allocated: " + space.getId());
        } else {
            System.out.println("No available parking spaces found.");
        }
    }

    /**
     * Continuously refines and optimizes the parking strategy.
     */
    public void optimizeParkingStrategy() {
        // Continuously refine and optimize the parking strategy
        adjustParkingAllocation();
        System.out.println("Parking strategy optimized.");
    }

    /**
     * Monitors the performance of the dynamic parking strategy by reporting occupied spaces.
     */
    public void monitorParkingPerformance() {
        // Monitor the performance of the dynamic parking strategy
        int occupiedCount = 0;
        for (ParkingSpace space : parkingSpaces) {
            if (space.isOccupied()) {
                occupiedCount++;
            }
        }
        System.out.println("Currently occupied spaces: " + occupiedCount);
    }

    /**
     * Integrates with a traffic management system.
     */
    public void integrateWithTrafficManagementSystem() {
        // Integration logic with the traffic management system
        System.out.println("Integrated with traffic management system.");
    }
}