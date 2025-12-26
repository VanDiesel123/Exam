import java.time.Duration;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        WeatherStation station = new WeatherStation();
        station.subscribe(new ConsoleClient("Mobile app"));
        station.subscribe(new ConsoleClient("Web dashboard"));

        WeatherProvider realProvider = new RealWeatherProvider();
        WeatherProvider proxyProvider = new CachingWeatherProvider(realProvider, Duration.ofSeconds(5));

        System.out.println("=== First fetch (fresh) ===");
        station.setWeatherData(proxyProvider.loadWeather());

        System.out.println("\n=== Second fetch within cache TTL (should use cache) ===");
        Thread.sleep(2000);
        station.setWeatherData(proxyProvider.loadWeather());

        System.out.println("\n=== Third fetch after cache expires (refresh) ===");
        Thread.sleep(6000);
        station.setWeatherData(proxyProvider.loadWeather());
    }
}
