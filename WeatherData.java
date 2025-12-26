import java.time.Instant;
import java.time.format.DateTimeFormatter;

public class WeatherData {
    private final double temperatureC;
    private final double humidityPercent;
    private final double pressureHpa;
    private final Instant timestamp;

    public WeatherData(double temperatureC, double humidityPercent, double pressureHpa, Instant timestamp) {
        this.temperatureC = temperatureC;
        this.humidityPercent = humidityPercent;
        this.pressureHpa = pressureHpa;
        this.timestamp = timestamp;
    }

    public static WeatherData of(double temperatureC, double humidityPercent, double pressureHpa) {
        return new WeatherData(temperatureC, humidityPercent, pressureHpa, Instant.now());
    }

    public double getTemperatureC() {
        return temperatureC;
    }

    public double getHumidityPercent() {
        return humidityPercent;
    }

    public double getPressureHpa() {
        return pressureHpa;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Temp=" + temperatureC + "C, humidity=" + humidityPercent + "%, pressure=" + pressureHpa
                + "hPa @ " + DateTimeFormatter.ISO_INSTANT.format(timestamp);
    }
}
