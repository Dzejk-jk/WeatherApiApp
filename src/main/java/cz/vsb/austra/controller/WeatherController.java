package cz.vsb.austra.controller;

import cz.vsb.austra.City;
import cz.vsb.austra.dto.CurrentWeatherDto;
import cz.vsb.austra.service.CurrentWeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class WeatherController{
    CurrentWeatherService service;

    @Autowired
    public WeatherController(CurrentWeatherService weatherService) {
        service = weatherService;
    }

    @CrossOrigin
    @GetMapping("/weather")
    public List<CurrentWeatherDto> getWeather() {
        List<CurrentWeatherDto> weatherList = new ArrayList<>();
        for (City cityEnum : City.values()) {
            weatherList.add(service.getWeatherForCity(cityEnum));
        }
        return weatherList;
    }

    @CrossOrigin
    @GetMapping("/weather/{city}")
    public CurrentWeatherDto getWeatherForCity(@PathVariable("city") String city) {
        City cityEnum = null;
        try {
            cityEnum = City.valueOf(city.toUpperCase());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return service.getWeatherForCity(cityEnum);
    }
}
