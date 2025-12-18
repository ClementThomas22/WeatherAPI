package com.example.apim2.clients;

import dto.open_weatherapi.Model200;
import feign.Param;
import feign.RequestLine;

public interface OpenWeatherClient {

  @RequestLine("GET /data/2.5/weather?q={city_name}&appid=8fdfcc7c10b55c00719e1113684dafe8&units=metric")
  Model200 getWeatherForCity(@Param("city_name") String cityName);

}
