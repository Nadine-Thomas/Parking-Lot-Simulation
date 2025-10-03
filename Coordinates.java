package cs2261Project2;

/**
 * Coordinates represents geographical coordinates with latitude and longitude.
 */
public class Coordinates {
    private double latitude;
    private double longitude;

    /**
     * Constructs a Coordinates object with the specified latitude and longitude.
     *
     * @param latitude  The latitude of the coordinates.
     * @param longitude The longitude of the coordinates.
     */
    public Coordinates(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /**
     * Returns the latitude of the coordinates.
     *
     * @return The latitude of the coordinates.
     */
    public double getLatitude() {
        return latitude;
    }

    /**
     * Returns the longitude of the coordinates.
     *
     * @return The longitude of the coordinates.
     */
    public double getLongitude() {
        return longitude;
    }
}