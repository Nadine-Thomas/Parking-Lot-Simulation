package cs2261Project2;

/**
 * NotificationManager handles sending notifications related to the parking system,
 * such as informing about parking space availability and reservation confirmations.
 */
public class NotificationManager {

    /**
     * Sends a notification with a specified message to a recipient.
     *
     * @param message   The message to be sent in the notification.
     * @param recipient The recipient of the notification.
     */
    public void sendNotification(String message, String recipient) {
        System.out.println("Send notification to " + recipient + ": " + message);
    }

    /**
     * Notifies when a parking space becomes available.
     *
     * @param space The parking space that has become available.
     */
    public void notifyParkingAvailable(ParkingSpace space) {
        String message = "Parking space " + space.getId() + " is available.";
        sendNotification(message, "Parking Manager"); // Example recipient
    }

    /**
     * Notifies about the confirmation of a reservation.
     *
     * @param reservation The reservation that has been confirmed.
     */
    public void notifyReservationConfirmation(Reservation reservation) {
        System.out.println("Reservation confirmed");
    }
}