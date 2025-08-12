package org.jithin.mock;

import lombok.extern.slf4j.Slf4j;
import org.jithin.common.kafka.CreateIoTEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Random;

@Component
@Slf4j
public class MockDataAdmin {

    private final KafkaProducerService kafkaProducerService;
    private final Random random = new Random();
    private final List<String> deviceIds = Arrays.asList(
            "af0f01a6-8653-4f13-8968-3f21a415e555",
            "b1a2a2b3-9c4d-5e6f-a7b8-d9e0f1a2b3c4",
            "c5d6e7f8-1a2b-3c4d-8e9f-a1b2c3d4e5f6"
    );

    public MockDataAdmin(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @Scheduled(fixedRate = 5000)
    void mockData(){
        log.info("mocking device data ...  ");


        String deviceId = deviceIds.get(random.nextInt(deviceIds.size()));
        CreateIoTEvent event = new CreateIoTEvent(
                deviceId,
                round(20.0 + (25.0 * random.nextDouble()), 2),
                getCurrentYearAndMonth(),
                OffsetDateTime.now(ZoneOffset.UTC)
        );
        kafkaProducerService.send(event);
    }

    private String getCurrentYearAndMonth(){
        ZonedDateTime now = ZonedDateTime.now();
        return now.getYear()+"_"+ now.getMonthValue();
    }

    private static double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();
        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }
}





















