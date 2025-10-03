package cs2261Project2;

public class EnvironmentalSensor {

    /**
     * Reads the current temperature.
     * @return The current temperature in degrees Fahrenheit.
     */
    public double readTemperature() {
        // Simulate reading temperature; replace with real sensor data in practice
        return 80.0;
    }

    /**
     * Reads the current humidity level.
     * @return The current humidity percentage.
     */
    public double readHumidity() {
        // Simulate reading humidity; replace with real sensor data in practice
        return 30.4;
    }

    /**
     * Detects if there is a fire.
     * @return True if fire is detected, otherwise false.
     */
    public boolean detectFire() {
        // Simulate fire detection; replace with real sensor logic in practice
        return Math.random() < 0.1; // 10% chance of detecting a fire
    }
}