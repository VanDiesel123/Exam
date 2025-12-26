import java.util.Random;

public class RealWeatherProvider implements WeatherProvider {
    private final Random random = new Random();

    @Override
    public WeatherData loadWeather() {
        double temperature = roundToTenth(-10 + random.nextDouble() * 40);
        double humidity = roundToTenth(30 + random.nextDouble() * 60);
        double pressure = roundToTenth(980 + random.nextDouble() * 40);
        return WeatherData.of(temperature, humidity, pressure);
    }

    private double roundToTenth(double value) {
        return Math.round(value * 10.0) / 10.0;
    }
}
