import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements WeatherSubject {
    private final List<WeatherObserver> observers = new ArrayList<>();
    private WeatherData currentData;

    @Override
    public void subscribe(WeatherObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(WeatherObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        if (currentData == null) {
            return;
        }
        for (WeatherObserver observer : observers) {
            observer.update(currentData);
        }
    }

    public void setWeatherData(WeatherData data) {
        this.currentData = data;
        notifyObservers();
    }

    public WeatherData getCurrentData() {
        return currentData;
    }
}
