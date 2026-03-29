package com.it.meteostationdatareciever.controller;

import com.it.meteostationdatareciever.dto.Dht11SensorReadingDTO;
import com.it.meteostationdatareciever.service.Dht11SensorReadingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/data")
@RequiredArgsConstructor
public class Dht11SensorReadingController {

    private final Dht11SensorReadingService dht11SensorReadingService;

    @PostMapping("/saveAllData")
    public ResponseEntity<String> saveAllData (@RequestBody List<Dht11SensorReadingDTO> sensorReadingList ) {
        if(!sensorReadingList.isEmpty()){
            dht11SensorReadingService.saveAllData(sensorReadingList);
        }
        return ResponseEntity.ok("Data saved correctly");
    }

}
