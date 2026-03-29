package com.it.meteostationdatareciever.service;

import com.it.meteostationdatareciever.dto.Dht11SensorReadingDTO;
import com.it.meteostationdatareciever.mapper.Dht11SensorReadingMapper;
import com.it.meteostationdatareciever.models.Dht11SensorReading;
import com.it.meteostationdatareciever.repository.Dht11SensorReadingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class Dht11SensorReadingService {

    private final Dht11SensorReadingMapper dht11SensorReadingMapper;
    private final Dht11SensorReadingRepository dht11SensorReadingRepository;

    public void saveAllData(List<Dht11SensorReadingDTO> sensorReadingList) {
        List<Dht11SensorReading> entityList = dht11SensorReadingMapper.toEntityList(sensorReadingList);
        log.info("Entity List  to save: {]" ,entityList);
        dht11SensorReadingRepository.saveAll(entityList);
        log.info("Entity saved correctly");
    }
}
