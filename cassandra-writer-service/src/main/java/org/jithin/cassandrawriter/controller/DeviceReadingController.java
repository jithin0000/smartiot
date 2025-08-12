package org.jithin.cassandrawriter.controller;

import org.jithin.cassandrawriter.entity.Readings;
import org.jithin.cassandrawriter.repository.ReadingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping()
public class DeviceReadingController {


    private final ReadingRepository repository;

    public DeviceReadingController(ReadingRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<Readings>> getDeviceReading(@PathVariable String id){
        String year_month = ZonedDateTime.now().getYear()+"_"+ZonedDateTime.now().getMonthValue();
        return ResponseEntity.ok(
                repository.findFirstHundredReadingOfByDeviceID(UUID.fromString(id),year_month)
        );
    }
}
