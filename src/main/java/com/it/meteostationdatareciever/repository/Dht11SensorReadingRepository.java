package com.it.meteostationdatareciever.repository;

import com.it.meteostationdatareciever.models.Dht11SensorReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Dht11SensorReadingRepository extends JpaRepository<Dht11SensorReading, Long> { }
