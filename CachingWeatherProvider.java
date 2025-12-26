import java.time.Duration;
import java.time.Instant;

public class CachingWeatherProvider implements WeatherProvider {
    private final WeatherProvider origin;
    private final Duration cacheTtl;
    private WeatherData cachedData;
    private Instant lastUpdated;

    public CachingWeatherProvider(WeatherProvider origin, Duration cacheTtl) {
        this.origin = origin;
        this.cacheTtl = cacheTtl;
    }

    @Override
    public WeatherData loadWeather() {
        Instant now = Instant.now();
        if (isCacheFresh(now)) {
            System.out.println("Proxy: returning cached weather data");
            return cachedData;
        }
        cachedData = origin.loadWeather();
        lastUpdated = now;
        System.out.println("Proxy: refreshed weather data from source");
        return cachedData;
    }

    private boolean isCacheFresh(Instant now) {
        if (cachedData == null || lastUpdated == null) {
            return false;
        }
        return Duration.between(lastUpdated, now).compareTo(cacheTtl) < 0;
    }
}
