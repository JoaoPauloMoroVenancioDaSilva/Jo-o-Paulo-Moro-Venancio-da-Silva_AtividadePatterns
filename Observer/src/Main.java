public class Main {

    public static void main(String[] args) {

        WeatherStation station = new WeatherStation();

        ConsoleDisplay display = new ConsoleDisplay();
        FanController  fan     = new FanController();

        station.subscribe(display);
        station.subscribe(fan);

        System.out.println("--- setTemperature(26) ---");
        station.setTemperature(26);

        System.out.println("--- setTemperature(30) ---");
        station.setTemperature(30);

        station.unsubscribe(display);

        System.out.println("--- setTemperature(27) [display removido] ---");
        station.setTemperature(27);
    }
}