
class FanController implements TemperatureObserver {

    private static final double THRESHOLD = 28.0;

    @Override
    public void onTemperatureChanged(double temp) {
        if (temp > THRESHOLD) {
            System.out.println("Ventilador: LIGAR");
        } else {
            System.out.println("Ventilador: DESLIGAR");
        }
    }
}
