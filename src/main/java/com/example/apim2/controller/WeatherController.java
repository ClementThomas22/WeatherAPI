package com.example.apim2.controller;

import com.example.apim2.business.WeatherBusiness;
import com.example.apim2.entity.WeatherEntity;
import dto.open_weatherapi.Model200;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Controller;

@Controller
@Path("/weather")
public class WeatherController {

  private final WeatherBusiness weatherBusiness;

  public WeatherController(WeatherBusiness weatherBusiness) {
    this.weatherBusiness = weatherBusiness;
  }

  @GET
  @Path("/{cityID}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response getWeatherForCity(@PathParam("cityID") Integer cityID) {
    WeatherEntity weather = weatherBusiness.getWeatherForCity(cityID);
    return Response.ok(weather).build();
  }


}
