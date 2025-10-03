package cs2261Project2;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Main class for the parking system application.
 * Provides a menu-driven interface for users to interact with the parking system.
 */
public class TestMain {
    private static ParkingLot parkingLot = new ParkingLot(10, 10, 5); // Example initialization
    private static ReservationManager reservationManager = new ReservationManager();
    private static Scanner in = new Scanner(System.in);

    // Arrays to keep track of parked vehicles and their parking start time
    private static String[] parkedVehiclePlates = new String[100];
    private static ParkingSpace[] parkedSpaces = new ParkingSpace[100];
    private static LocalDateTime[] parkedTimes = new LocalDateTime[100];
    private static Duration[] parkedDurations = new Duration[100]; // Array to keep track of reservation durations
    private static int parkedCount = 0;

    /**
     * Main method that runs the parking system menu.
     * Provides options to view spaces, reserve spaces, manage reservations, make payments, park vehicles, and exit.
     */
    public static void main(String[] args) {
        while (true) {
            System.out.println("Menu:");
            System.out.println("1. View Available Parking Spaces");
            System.out.println("2. Reserve a Parking Space");
            System.out.println("3. Manage Reservations");
            System.out.println("4. Make a Payment");
            System.out.println("5. Park Vehicle");
            System.out.println("6. Exit Parking");
            System.out.println("7. Settings");
            System.out.println("8. Exit");
            System.out.print("Select an option: ");
            int option = in.nextInt();
            in.nextLine(); // Consume newline

            switch (option) {
                case 1:
                    viewAvailableParkingSpaces();
                    break;
                case 2:
                    reserveParkingSpace();
                    break;
                case 3:
                    manageReservations();
                    break;
                case 4:
                    makePayment();
                    break;
                case 5:
                    parkVehicle();
                    break;
                case 6:
                    exitParking();
                    break;
                case 7:
                    settings();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    /**
     * Displays available parking spaces based on user-selected type.
     */
    private static void viewAvailableParkingSpaces() {
        System.out.println("Available Parking Spaces:");
        System.out.println("1. Standard");
        System.out.println("2. Compact");
        System.out.println("3. Disabled-Accessible");
        System.out.print("Choose space type: ");
        int typeOption = in.nextInt();
        in.nextLine(); // Consume newline

        String sizeType = switch (typeOption) {
            case 1 -> "standard";
            case 2 -> "compact";
            case 3 -> "disabled-accessible";
            default -> {
                System.out.println("Invalid type. Showing all available spaces.");
                yield "";
            }
        };

        for (ParkingSpace space : parkingLot.getParkingSpaces()) {
            if (!space.isOccupied() && !space.isReserved() && (sizeType.isEmpty() || space.getSize().equals(sizeType))) {
                System.out.println("Space ID: " + space.getId() + ", Type: " + space.getSize());
            }
        }
    }

    /**
     * Allows the user to reserve a parking space for a vehicle.
     */
    private static void reserveParkingSpace() {
        System.out.print("Enter vehicle license plate number: ");
        String licensePlate = in.nextLine();
        System.out.print("Enter vehicle type: ");
        String vehicleType = in.nextLine();
        Vehicle vehicle = new Vehicle(licensePlate, vehicleType, null);

        System.out.println("Choose preferred parking space type:");
        System.out.println("1. Standard");
        System.out.println("2. Compact");
        System.out.println("3. Disabled-Accessible");
        System.out.print("Select type: ");
        int typeOption = in.nextInt();
        in.nextLine(); // Consume newline

        String sizeType = switch (typeOption) {
            case 1 -> "standard";
            case 2 -> "compact";
            case 3 -> "disabled-accessible";
            default -> {
                System.out.println("Invalid type. Choosing any available space.");
                yield "";
            }
        };

        ParkingSpace spaceToReserve = getAvailableSpace(sizeType);

        if (spaceToReserve != null) {
            System.out.print("Enter reservation duration (hours): ");
            int hours = in.nextInt();
            in.nextLine(); // Consume newline
            Duration duration = Duration.ofHours(hours);
            reservationManager.makeReservation(vehicle, spaceToReserve, duration);
            System.out.println("Reservation made for space ID: " + spaceToReserve.getId());
        } else {
            System.out.println("No available parking spaces of the selected type.");
        }
    }

    /**
     * Allows the user to manage current reservations and cancel them if needed.
     */
    private static void manageReservations() {
        List<Reservation> allReservations = reservationManager.getAllReservations();
        System.out.println("Current Reservations:");
        if (allReservations.isEmpty()) {
            System.out.println("No current reservations.");
        } else {
            for (Reservation reservation : allReservations) {
                ParkingSpace space = reservation.getSpace();
                System.out.println("Vehicle: " + reservation.getVehicle().getLicensePlateNumber() +
                        ", Space ID: " + space.getId() +
                        ", Duration: " + reservation.getDuration().toHours() + " hours" +
                        ", Reserved until: " + reservation.getExpiryTime());
            }
        }

        System.out.print("Do you want to cancel a reservation? (yes/no): ");
        String response = in.nextLine();
        if ("yes".equalsIgnoreCase(response)) {
            System.out.print("Enter vehicle license plate number to cancel reservation: ");
            String licensePlate = in.nextLine();
            Reservation reservationToCancel = reservationManager.getReservationByVehicle(licensePlate);
            if (reservationToCancel != null) {
                reservationManager.cancelReservation(reservationToCancel);
                System.out.println("Reservation cancelled for vehicle: " + licensePlate);
            } else {
                System.out.println("No reservation found for vehicle: " + licensePlate);
            }
        }
    }

    /**
     * Handles payment processing for the parking fee based on the reservation.
     */
    private static void makePayment() {
        System.out.print("Enter vehicle license plate number: ");
        String licensePlate = in.nextLine();
        Reservation reservation = reservationManager.getReservationByVehicle(licensePlate);

        if (reservation != null) {
            double fee = reservationManager.calculateFinalParkingFee(reservation);
            System.out.println("Total fee: $" + fee);

            System.out.println("Select payment method:");
            System.out.println("1. Credit Card");
            System.out.println("2. Debit Card");
            System.out.println("3. Cashless Payment");
            System.out.print("Choose payment method: ");
            int paymentOption = in.nextInt();
            in.nextLine(); // Consume newline

            switch (paymentOption) {
                case 1:
                    System.out.println("Processing Credit Card payment...");
                    break;
                case 2:
                    System.out.println("Processing Debit Card payment...");
                    break;
                case 3:
                    System.out.println("Processing Cashless Payment...");
                    break;
                default:
                    System.out.println("Invalid payment method. Payment not processed.");
                    break;
            }
        } else {
            System.out.println("No reservation found for vehicle: " + licensePlate);
        }
    }

    /**
     * Handles parking a vehicle by marking the parking space as occupied.
     */
    private static void parkVehicle() {
        System.out.print("Enter vehicle license plate number: ");
        String licensePlate = in.nextLine();
        Reservation reservation = reservationManager.getReservationByVehicle(licensePlate);

        if (reservation != null) {
            ParkingSpace space = reservation.getSpace();
            if (space != null && !space.isOccupied()) {
                Vehicle vehicle = reservation.getVehicle();
                space.setOccupied(true); // Mark space as occupied

                // Add vehicle to parked arrays with current time and reservation details
                parkedVehiclePlates[parkedCount] = licensePlate;
                parkedSpaces[parkedCount] = space;
                parkedTimes[parkedCount] = LocalDateTime.now();
                parkedDurations[parkedCount] = reservation.getDuration(); // Store reservation duration
                parkedCount++;

                reservationManager.cancelReservation(reservation); // Cancel reservation as the vehicle is parked
                System.out.println("Vehicle " + licensePlate + " parked in space ID: " + space.getId());
            } else {
                System.out.println("No available space to park.");
            }
        } else {
            System.out.println("No reservation found for vehicle: " + licensePlate);
        }
    }

    /**
     * Handles the process of a vehicle exiting the parking lot and finalizing the payment.
     */
    private static void exitParking() {
        System.out.print("Enter vehicle license plate number: ");
        String licensePlate = in.nextLine();
        boolean vehicleFound = false;

        // Find the vehicle in the parked arrays
        for (int i = 0; i < parkedCount; i++) {
            if (parkedVehiclePlates[i] != null && parkedVehiclePlates[i].equals(licensePlate)) {
                ParkingSpace space = parkedSpaces[i];
                LocalDateTime startTime = parkedTimes[i];
                Duration reservedDuration = parkedDurations[i]; // Use stored reservation duration

                if (space != null && space.isOccupied() && startTime != null) {
                    // Calculate parking fee based on reservation duration
                    double finalFee = calculateParkingFee(reservedDuration);
                    System.out.println("Final parking fee for vehicle " + licensePlate + ": $" + finalFee);

                    // Confirm exit from parking
                    System.out.print("Confirm exit? (yes/no): ");
                    String response = in.nextLine();
                    if ("yes".equalsIgnoreCase(response)) {
                        // Proceed with payment
                        System.out.println("Select payment method:");
                        System.out.println("1. Credit Card");
                        System.out.println("2. Debit Card");
                        System.out.println("3. Cashless Payment");
                        System.out.print("Choose payment method: ");
                        int paymentOption = in.nextInt();
                        in.nextLine(); // Consume newline

                        switch (paymentOption) {
                            case 1:
                                System.out.println("Processing Credit Card payment...");
                                break;
                            case 2:
                                System.out.println("Processing Debit Card payment...");
                                break;
                            case 3:
                                System.out.println("Processing Cashless Payment...");
                                break;
                            default:
                                System.out.println("Invalid payment method. Payment not processed.");
                                break;
                        }

                        // Mark space as available and remove vehicle from parked arrays
                        space.setOccupied(false);
                        for (int j = i; j < parkedCount - 1; j++) {
                            parkedVehiclePlates[j] = parkedVehiclePlates[j + 1];
                            parkedSpaces[j] = parkedSpaces[j + 1];
                            parkedTimes[j] = parkedTimes[j + 1];
                            parkedDurations[j] = parkedDurations[j + 1];
                        }
                        parkedVehiclePlates[parkedCount - 1] = null;
                        parkedSpaces[parkedCount - 1] = null;
                        parkedTimes[parkedCount - 1] = null;
                        parkedDurations[parkedCount - 1] = null;
                        parkedCount--;

                        System.out.println("Vehicle " + licensePlate + " has exited. Space ID: " + space.getId());
                    } else {
                        System.out.println("Exit cancelled.");
                    }
                } else {
                    System.out.println("Vehicle not found in parked spaces.");
                }
                vehicleFound = true;
                break; // Exit loop after handling the vehicle
            }
        }

        if (!vehicleFound) {
            System.out.println("No vehicle found with license plate: " + licensePlate);
        }
    }

    /**
     * Displays and manages application settings.
     */
    private static void settings() {
        int choice = 0;

        while (choice != 3) {
            System.out.println("Settings Menu:");
            System.out.println("1. Select Language");
            System.out.println("2. Update Contact Information");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = in.nextInt();
            in.nextLine();  // Consume newline left-over

            switch (choice) {
                case 1:
                    selectLanguage(in);
                    break;
                case 2:
                    updateContactInfo(in);
                    break;
                case 3:
                    System.out.println("Exiting Settings Menu.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Allows the user to select the language for the application.
     * @param scanner Scanner object for input
     */
    private static void selectLanguage(Scanner scanner) {
        System.out.println("Select Language:");
        System.out.println("1. English");
        System.out.println("2. Spanish");
        System.out.println("3. French");
        System.out.println("4. German");
        System.out.print("Enter your choice: ");
        int languageChoice = scanner.nextInt();
        scanner.nextLine();  // Consume newline left-over

        String userLanguage = "English";

        switch (languageChoice) {
            case 1:
                userLanguage = "English";
                break;
            case 2:
                userLanguage = "Spanish";
                break;
            case 3:
                userLanguage = "French";
                break;
            case 4:
                userLanguage = "German";
                break;
            default:
                System.out.println("Invalid choice. Language not changed.");
                return;
        }
        System.out.println("Language set to " + userLanguage);
    }

    /**
     * Updates the user's contact information.
     * @param scanner Scanner object for input
     */
    private static void updateContactInfo(Scanner scanner) {
        String contactInfo = "not set";
        System.out.print("Enter new contact information: ");
        contactInfo = scanner.nextLine();
        System.out.println("Contact information updated to: " + contactInfo);
    }

    /**
     * Finds an available parking space based on the specified size type.
     * @param sizeType Type of parking space (standard, compact, disabled-accessible)
     * @return An available ParkingSpace object or null if no space is available
     */
    private static ParkingSpace getAvailableSpace(String sizeType) {
        for (ParkingSpace space : parkingLot.getParkingSpaces()) {
            if (!space.isOccupied() && !space.isReserved() && (sizeType.isEmpty() || space.getSize().equals(sizeType))) {
                return space;
            }
        }
        return null;
    }

    /**
     * Calculates the parking fee based on the reservation duration.
     * @param duration Duration of the reservation
     * @return Calculated parking fee
     */
    private static double calculateParkingFee(Duration duration) {
        // Example fee calculation: $5 per hour
        double ratePerHour = 5.0;
        return duration.toHours() * ratePerHour;
    }
}