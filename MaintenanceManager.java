package cs2261Project2;

/**
 * MaintenanceManager handles scheduling maintenance tasks, performing inspections,
 * and addressing repair requests for the parking system.
 */
public class MaintenanceManager {

    /**
     * Schedules a maintenance task.
     *
     * @param task The maintenance task to be scheduled.
     */
    public void scheduleMaintenance(String task) {
        System.out.println("Maintenance task scheduled: " + task);
    }

    /**
     * Performs an inspection of the parking system.
     */
    public void performInspection() {
        System.out.println("Performing inspection...");
    }

    /**
     * Handles a repair request.
     *
     * @param issue The issue or problem that needs to be repaired.
     */
    public void handleRepairRequest(String issue) {
        System.out.println("Handling repair request: " + issue);
    }
}