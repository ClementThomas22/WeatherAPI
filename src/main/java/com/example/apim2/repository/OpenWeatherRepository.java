package com.example.apim2.repository;

import com.example.apim2.clients.OpenWeatherClient;
import dto.open_weatherapi.Model200;
import jakarta.inject.Inject;
import org.springframework.stereotype.Component;

import java.rmi.MarshalledObject;

@Component
public class OpenWeatherRepository {

  @Inject
  private OpenWeatherClient openWeatherClient;

  public Model200 getOpenWeather(String cityName){
    return openWeatherClient.getWeatherForCity(cityName);
  }
}
