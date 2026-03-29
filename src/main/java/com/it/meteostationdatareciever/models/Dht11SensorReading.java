package com.it.meteostationdatareciever.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "Dhtt11_Sensor_Reading")
@Data
public class Dht11SensorReading {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(name = "temperature")
    private long temperature;

    @Column(name = "humidity")
    private long humidity;

    @Column(name = "reading_time")
    private long readingTime;

}
