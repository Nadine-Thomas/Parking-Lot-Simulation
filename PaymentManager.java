package cs2261Project2;

import java.time.Duration;

/**
 * PaymentManager handles the calculation of parking fees, payment processing, and receipt generation.
 */
public class PaymentManager {

    /**
     * Calculates the parking fee based on the duration of parking and the type of vehicle.
     *
     * @param duration The duration for which the vehicle was parked.
     * @param vehicleType The type of vehicle (e.g., "standard", "compact", "disabled-accessible").
     * @return The total parking fee for the given duration and vehicle type.
     */
    public double calculateParkingFee(Duration duration, String vehicleType) {
        double ratePerHour;

        // Determine rate per hour based on vehicle type
        if ("standard".equalsIgnoreCase(vehicleType)) {
            ratePerHour = 2.0;
        } else if ("compact".equalsIgnoreCase(vehicleType)) {
            ratePerHour = 1.5;
        } else if ("disabled-accessible".equalsIgnoreCase(vehicleType)) {
            ratePerHour = 3.0;
        } else {
            // Default rate for unknown vehicle types
            ratePerHour = 2.0;
        }

        // Calculate total fee based on duration
        return duration.toHours() * ratePerHour;
    }

    /**
     * Processes the payment and generates a payment receipt.
     *
     * @param amount The amount to be paid.
     * @param paymentMethod The method used for payment (e.g., "credit card", "cash").
     * @param vehicle The vehicle associated with the payment.
     * @return A PaymentReceipt object containing details of the payment.
     */
    public PaymentReceipt processPayment(double amount, String paymentMethod, Vehicle vehicle) {
        // Assume payment processing logic here
        return new PaymentReceipt(vehicle, amount, paymentMethod);
    }

    /**
     * Generates a receipt for a reservation.
     *
     * @param reservation The reservation for which the receipt is generated.
     * @return A Receipt object containing details of the reservation.
     */
    public Receipt generateReceipt(Reservation reservation) {
        double amount = calculateParkingFee(reservation.getDuration(), reservation.getVehicle().getVehicleType());
        return new Receipt(reservation.getVehicle(), amount);
    }
}

/**
 * PaymentReceipt represents a detailed payment receipt including payment method.
 */
class PaymentReceipt {
    private Vehicle vehicle;
    private double amount;
    private String paymentMethod;

    /**
     * Constructs a PaymentReceipt with the specified details.
     *
     * @param vehicle The vehicle associated with the payment.
     * @param amount The amount paid.
     * @param paymentMethod The method used for payment.
     */
    public PaymentReceipt(Vehicle vehicle, double amount, String paymentMethod) {
        this.vehicle = vehicle;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String toString() {
        return "Receipt: Vehicle " + vehicle.getLicensePlateNumber() +
                " - Amount: " + amount +
                " - Payment Method: " + paymentMethod;
    }
}

/**
 * Receipt represents a simple payment receipt without payment method details.
 */
class Receipt {
    private Vehicle vehicle;
    private double amount;

    /**
     * Constructs a Receipt with the specified details.
     *
     * @param vehicle The vehicle associated with the payment.
     * @param amount The amount paid.
     */
    public Receipt(Vehicle vehicle, double amount) {
        this.vehicle = vehicle;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Receipt: Vehicle " + vehicle.getLicensePlateNumber() +
                " - Amount: " + amount;
    }
}