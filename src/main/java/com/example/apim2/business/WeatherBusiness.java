package com.example.apim2.business;

import com.example.apim2.entity.WeatherEntity;
import com.example.apim2.mapper.WeatherMapper;
import com.example.apim2.repository.CityRepository;
import com.example.apim2.repository.OpenWeatherRepository;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;

@Service
public class WeatherBusiness {

  @Inject
  private CityRepository cityRepository;

  @Inject
  private OpenWeatherRepository openweatherRepository;

  public WeatherEntity getWeatherForCity(Integer cityID) {
    var city = cityRepository.getCityById(String.valueOf(cityID));
    var weather = openweatherRepository.getOpenWeather(city.getName());

    WeatherEntity weatherEntity = new WeatherEntity();
    WeatherMapper weatherMapper = new WeatherMapper();

    weatherEntity = weatherMapper.toEntity(weather);
    weatherEntity.setCity(city);

    return weatherEntity;
  }

}
