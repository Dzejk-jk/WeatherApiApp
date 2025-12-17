package cz.vsb.austra.service;

import cz.vsb.austra.City;
import cz.vsb.austra.connector.WeatherApiCurrentConnector;
import cz.vsb.austra.dto.CurrentWeatherDto;
import cz.vsb.austra.dto.WeatherApiCurrentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CurrentWeatherService {
    WeatherApiCurrentConnector connector;

    @Autowired
    public CurrentWeatherService(WeatherApiCurrentConnector connector) {
        this.connector = connector;
    }

    public CurrentWeatherDto getWeatherForCity(City cityEnum) {
        WeatherApiCurrentDto dataFromApi = connector.getWeatherForCity(cityEnum.name());
        return transformDto(dataFromApi);
    }
    public CurrentWeatherDto transformDto(WeatherApiCurrentDto dataFromApi) {
        CurrentWeatherDto result = new CurrentWeatherDto();
        result.setLocation(dataFromApi.getLocation().getName());
        result.setRel_humidity(dataFromApi.getCurrent().getHumidity());
        result.setTimestamp(dataFromApi.getCurrent().getLast_updated());
        result.setTemp_celsius(dataFromApi.getCurrent().getTemp_c());
        result.setWeatherDescription(dataFromApi.getCurrent().getCondition().getText());
        result.setWindSpeed_mps(dataFromApi.getCurrent().getWind_kph()/3.6);
        result.setWindDirection(dataFromApi.getCurrent().getWind_dir());
        return result;
    }
}
