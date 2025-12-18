package com.example.apim2.mapper;

import com.example.apim2.entity.CityEntity;
import dto.weatherapi.City;
import dto.weatherapi.Position;

public class CityMapper {

  public static City toDto(final CityEntity entity){
    var dto = new City();
    dto.setId(entity.getId());
    dto.setName(entity.getName());
    dto.setCountry(entity.getCountry());
    dto.setRegion(entity.getRegion());
    dto.setDepartment(entity.getDepartment());
    dto.setAltitude(entity.getAltitude());
    var position = new Position();
    position.setLatitude(entity.getPosition().getLatitude());
    position.setLongitude(entity.getPosition().getLongitude());
    dto.setPosition(position);
    dto.setZipCode(entity.getZipCode());
    return dto;
  }

  public static CityEntity toEntity(final City dto){
    var entity = new CityEntity();
    entity.setId(dto.getId());
    entity.setName(dto.getName());
    entity.setCountry(dto.getCountry());
    entity.setRegion(dto.getRegion());
    entity.setDepartment(dto.getDepartment());
    entity.setAltitude(dto.getAltitude());
    var position = new Position();
    position.setLongitude(dto.getPosition().getLongitude());
    position.setLatitude(dto.getPosition().getLatitude());
    entity.setPosition(position);
    entity.setZipCode(dto.getZipCode());
    return entity;
  }
}
