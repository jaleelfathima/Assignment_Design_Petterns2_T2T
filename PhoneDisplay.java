public class PhoneDisplay implements Observer {
    @Override
    public void update(int temperature, int humidity) {
        System.out.println("Phone Display: Temp = " + temperature + "°C, Humidity = " + humidity + "%");
    }
}