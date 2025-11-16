public class TVDisplay implements Observer {
    @Override
    public void update(int temperature, int humidity) {
        System.out.println("TV Display: Temp = " + temperature + "°C, Humidity = " + humidity + "%");
    }
}