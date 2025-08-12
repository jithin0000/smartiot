package org.jithin.cassandrawriter.kafka.consumer;

import lombok.extern.slf4j.Slf4j;
import org.jithin.cassandrawriter.entity.ReadingPrimaryKey;
import org.jithin.cassandrawriter.entity.Readings;
import org.jithin.cassandrawriter.repository.ReadingRepository;
import org.jithin.common.kafka.CreateIoTEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class DeviceReadingConsumerService {
    private final ReadingRepository repository;


    public DeviceReadingConsumerService(ReadingRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "iot-data", groupId = "cassandra-writer-group")
    void deviceListener(CreateIoTEvent payload) {
        log.info("Received Event from {} of {} ",payload.device_id(), payload.reading());

        try {

            Readings readings = Readings.builder()
                    .reading(payload.reading())
                    .readingPrimaryKey(
                            ReadingPrimaryKey.builder().
                                    deviceId(UUID.fromString(payload.device_id()))
                                    .yearMonth(payload.year_month()).eventTimestamp(payload.time_stamp().toInstant()).build()).build();

            repository.save(readings);

        } catch (Exception e) {
            log.error("Failed to save device {} reading {} ", payload.device_id(), payload.reading());
        }

    }
}


























