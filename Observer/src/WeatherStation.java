import java.util.ArrayList;
import java.util.List;

public class WeatherStation {

    private final List<TemperatureObserver> observers = new ArrayList<>();
    private double temperature;

    //Gerenciamento de observers

    public void subscribe(TemperatureObserver o) {
        observers.add(o);
    }

    public void unsubscribe(TemperatureObserver o) {
        observers.remove(o);
    }

    // Atualização de estado

    public void setTemperature(double temp) {
        this.temperature = temp;
        notifyObservers();
    }

    // Notificação interna

    private void notifyObservers() {
        for (TemperatureObserver o : observers) {
            o.onTemperatureChanged(temperature);
        }
    }
}