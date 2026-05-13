package hr.algebra.iisusersbackend.dto;

public class DhmzWeatherItem {

    private String city;
    private String temperature;

    public DhmzWeatherItem() {
    }

    public DhmzWeatherItem(String city, String temperature) {
        this.city = city;
        this.temperature = temperature;
    }

    public String getCity() {
        return city;
    }

    public String getTemperature() {
        return temperature;
    }
}