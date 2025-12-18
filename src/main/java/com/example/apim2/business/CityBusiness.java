package com.example.apim2.business;

import com.example.apim2.entity.CityEntity;
import com.example.apim2.repository.CityRepository;
import dto.weatherapi.City;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;
import static com.example.apim2.mapper.CityMapper.toDto;
import static com.example.apim2.mapper.CityMapper.toEntity;
@Service
public class CityBusiness {

  @Inject
  private CityRepository cityRepository;

  public void createCity(CityEntity city) {
    cityRepository.addCity(toDto(city));
  }

  public CityEntity getCityById(String id) {
    City city = cityRepository.getCityById(String.valueOf(id));
    return toEntity(city);
  }
}
