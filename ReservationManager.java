package cs2261Project2;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Reservation represents a booking of a parking space for a vehicle.
 */
class Reservation {
    private Vehicle vehicle;
    private ParkingSpace space;
    private Duration duration;
    private LocalDateTime reservationTime;
    private LocalDateTime expiryTime;

    /**
     * Constructs a Reservation with the specified vehicle, parking space, and duration.
     *
     * @param vehicle The vehicle being reserved.
     * @param space The parking space being reserved.
     * @param duration The duration of the reservation.
     */
    public Reservation(Vehicle vehicle, ParkingSpace space, Duration duration) {
        this.vehicle = vehicle;
        this.space = space;
        this.duration = duration;
        this.reservationTime = LocalDateTime.now();
        this.expiryTime = reservationTime.plus(duration);
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpace getSpace() {
        return space;
    }

    public Duration getDuration() {
        return duration;
    }

    public LocalDateTime getReservationTime() {
        return reservationTime;
    }

    public LocalDateTime getExpiryTime() {
        return expiryTime;
    }
}

/**
 * ReservationManager manages parking space reservations, including making, canceling, and retrieving reservations.
 */
public class ReservationManager {
    private List<Reservation> reservations = new ArrayList<>();

    /**
     * Makes a reservation for a vehicle in a specific parking space for a given duration.
     *
     * @param vehicle The vehicle to be reserved.
     * @param space The parking space to be reserved.
     * @param duration The duration of the reservation.
     */
    public void makeReservation(Vehicle vehicle, ParkingSpace space, Duration duration) {
        Reservation reservation = new Reservation(vehicle, space, duration);
        reservations.add(reservation);
        space.reserveSpace(duration);
    }

    /**
     * Cancels a specific reservation and updates the parking space.
     *
     * @param reservation The reservation to be canceled.
     */
    public void cancelReservation(Reservation reservation) {
        reservation.getSpace().cancelReservation();
        reservations.remove(reservation);
    }

    /**
     * Retrieves all current reservations.
     *
     * @return A list of all reservations.
     */
    public List<Reservation> getAllReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Retrieves a reservation based on the vehicle's license plate number.
     *
     * @param licensePlate The license plate number of the vehicle.
     * @return The reservation associated with the given license plate, or null if not found.
     */
    public Reservation getReservationByVehicle(String licensePlate) {
        for (Reservation reservation : reservations) {
            if (reservation.getVehicle().getLicensePlateNumber().equals(licensePlate)) {
                return reservation;
            }
        }
        return null;
    }

    /**
     * Calculates the final parking fee for a reservation based on the reserved duration.
     *
     * @param reservation The reservation for which the fee is to be calculated.
     * @return The final parking fee.
     */
    public double calculateFinalParkingFee(Reservation reservation) {
        Duration duration = reservation.getDuration();
        double hourlyRate = 5.0; // Example hourly rate
        long hoursReserved = duration.toHours();
        return hourlyRate * hoursReserved;
    }
}

