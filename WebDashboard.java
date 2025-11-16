public class WebDashboard implements Observer {
    @Override
    public void update(int temperature, int humidity) {
        System.out.println("Web Dashboard: Temp = " + temperature + "°C, Humidity = " + humidity + "%");
    }
}