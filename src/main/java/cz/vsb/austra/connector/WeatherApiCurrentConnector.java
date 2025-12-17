package cz.vsb.austra.connector;

import cz.vsb.austra.dto.WeatherApiCurrentDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URISyntaxException;

//https://api.weatherapi.com/v1/current.json?key=5b7843c5105e479dabf81227250812&q=Praha&aqi=no
@Component
public class WeatherApiCurrentConnector {
    private static String baseUrl = "https://api.weatherapi.com/v1/";
    private static String endpoint = "current.";
    private static String format = "json";
    private static String key = "5b7843c5105e479dabf81227250812";

    public WeatherApiCurrentDto getWeatherForCity(String city) {
        String url = baseUrl+endpoint+format+"?key="+key+"&q="+city;
        RestTemplate template = new RestTemplate();
        URI uri = null;
        try {
            uri = new URI(url);
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        ResponseEntity<WeatherApiCurrentDto> response = template.getForEntity(uri, WeatherApiCurrentDto.class);
        return response.getBody();
    }
}
