public class ConsoleClient implements WeatherObserver {
    private final String name;

    public ConsoleClient(String name) {
        this.name = name;
    }

    @Override
    public void update(WeatherData data) {
        System.out.println("[" + name + "] weather update: " + data);
    }
}
