package com.it.meteostationdatareciever.mapper;

import com.it.meteostationdatareciever.dto.Dht11SensorReadingDTO;
import com.it.meteostationdatareciever.models.Dht11SensorReading;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class Dht11SensorReadingMapper {

    public Dht11SensorReading toEntity (Dht11SensorReadingDTO dto) {
        Dht11SensorReading entity = new Dht11SensorReading();
        entity.setTemperature(dto.getTemperature());
        entity.setHumidity(dto.getHumidity());
        entity.setReadingTime(dto.getReadingTime());
        return entity;
    }

    public List<Dht11SensorReading> toEntityList (List<Dht11SensorReadingDTO> dtoList) {
        return dtoList.stream().map(this::toEntity).toList();
    }
}
