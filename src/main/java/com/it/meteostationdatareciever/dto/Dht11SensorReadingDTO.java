package com.it.meteostationdatareciever.dto;

import lombok.Data;

@Data
public class Dht11SensorReadingDTO {

    private long temperature;
    private long humidity;
    private long readingTime;

}
