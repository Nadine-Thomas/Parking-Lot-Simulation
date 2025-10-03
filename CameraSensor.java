package cs2261Project2;

/**
 * CameraSensor implements the ParkingSensor interface to provide vehicle detection
 * and status reporting using camera technology.
 */
public class CameraSensor implements ParkingSensor {
    private boolean vehicleDetected;
    private boolean powerStatus;
    private int resolutionWidth;
    private int resolutionHeight;
    private int frameRate;

    // Default constructor
    /**
     * Constructs a CameraSensor with default settings.
     */
    public CameraSensor() {
        this.vehicleDetected = false;
        this.powerStatus = false;
        this.resolutionWidth = 1920; // default width
        this.resolutionHeight = 1080; // default height
        this.frameRate = 30; // default frame rate
    }

    // Parameterized constructor
    /**
     * Constructs a CameraSensor with specified resolution and frame rate.
     *
     * @param resolutionWidth  The width of the camera resolution.
     * @param resolutionHeight The height of the camera resolution.
     * @param frameRate        The frame rate of the camera.
     */
    public CameraSensor(int resolutionWidth, int resolutionHeight, int frameRate) {
        this.vehicleDetected = false;
        this.powerStatus = false;
        this.resolutionWidth = resolutionWidth;
        this.resolutionHeight = resolutionHeight;
        this.frameRate = frameRate;
    }

    /**
     * Simulates vehicle detection by randomly determining if a vehicle is detected.
     *
     * @return true if a vehicle is detected, false otherwise.
     */
    @Override
    public boolean detectVehicle() {
        // Simulate vehicle detection logic
        vehicleDetected = Math.random() < 0.5;
        return vehicleDetected;
    }

    /**
     * Returns the parking status based on vehicle detection.
     *
     * @return "Occupied" if a vehicle is detected, otherwise "Vacant".
     */
    @Override
    public String getParkingStatus() {
        return vehicleDetected ? "Occupied" : "Vacant";
    }

    /**
     * Sets up the camera sensor for operation by adjusting image processing parameters.
     */
    public void setup() {
        adjustImageProcessingParameters();
    }

    /**
     * Captures an image using the camera sensor.
     */
    public void captureImage() {
        System.out.println("Image captured");
    }

    /**
     * Processes an image to extract vehicle information such as license plate number.
     *
     * @param vehicle The vehicle whose information is to be processed.
     */
    public void processImage(Vehicle vehicle) {
        System.out.println("License plate number is: " + vehicle.getLicensePlateNumber());
    }

    /**
     * Returns the occupancy status based on vehicle detection.
     *
     * @return "Occupied" if a vehicle is detected, otherwise "Vacant".
     */
    public String getOccupancyStatus() {
        return vehicleDetected ? "Occupied" : "Vacant";
    }

    /**
     * Sets the resolution of the camera sensor.
     *
     * @param width  The width of the camera resolution.
     * @param height The height of the camera resolution.
     */
    public void setResolution(int width, int height) {
        this.resolutionWidth = width;
        this.resolutionHeight = height;
    }

    /**
     * Simulates adjusting the image processing parameters for the camera sensor.
     */
    public void adjustImageProcessingParameters() {
        System.out.println("Image processing parameters adjusted");
    }

    /**
     * Provides information about the camera sensor including model, manufacturer, and resolution.
     *
     * @return A string containing the sensor's model, manufacturer, and resolution.
     */
    public String getSensorInfo() {
        return "Camera Sensor Model XYZ, Manufacturer ABC, Resolution: " + resolutionWidth + "x" + resolutionHeight;
    }

    /**
     * Resets the camera sensor by clearing vehicle detection status.
     */
    public void reset() {
        vehicleDetected = false;
    }

    /**
     * Powers on the camera sensor.
     */
    public void powerOn() {
        powerStatus = true;
    }

    /**
     * Powers off the camera sensor.
     */
    public void powerOff() {
        powerStatus = false;
    }
}