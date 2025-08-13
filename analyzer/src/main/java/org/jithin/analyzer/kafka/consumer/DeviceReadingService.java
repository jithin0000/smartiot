package org.jithin.analyzer.kafka.consumer;


import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Materialized;
import org.jithin.analyzer.dto.DailySummary;
import org.jithin.analyzer.entity.DeviceSummary;
import org.jithin.analyzer.entity.SummaryId;
import org.jithin.analyzer.service.DeviceSummaryService;
import org.jithin.common.kafka.CreateIoTEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.support.serializer.JsonSerde;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
@Slf4j
public class DeviceReadingService {
    private final DeviceSummaryService deviceSummaryService;

    public DeviceReadingService(DeviceSummaryService deviceSummaryService) {
        this.deviceSummaryService = deviceSummaryService;
    }

    @Bean
    public KStream<String, CreateIoTEvent> consume(StreamsBuilder streamsBuilder) {
        JsonSerde<DailySummary> summarySerde = new JsonSerde<>(DailySummary.class);

        KStream<String, CreateIoTEvent> messageStream = streamsBuilder.stream("iot-data", Consumed.with(Serdes.String(), new JsonSerde<>(CreateIoTEvent.class)));

        messageStream.filter((key, reading) -> reading.reading() > 30.0f).foreach((key, reading) -> createAlert(reading));

        messageStream.groupByKey().aggregate(DailySummary::new, (key, reading, aggregate) -> {
            aggregate.setDeviceId(reading.device_id());
            aggregate.setDay(reading.time_stamp().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            return aggregate.update(reading.reading());
        }, Materialized.<String, DailySummary, org.apache.kafka.streams.state.KeyValueStore<org.apache.kafka.common.utils.Bytes, byte[]>>as("daily-summary-store").withKeySerde(Serdes.String()).withValueSerde(summarySerde)).toStream().foreach((key, summary) -> saveSummary(summary));


        return messageStream;


    }

    private void saveSummary(DailySummary summary) {
        try {
            log.info("saving summary {} ", summary);

            SummaryId id = SummaryId.builder().summaryDate(LocalDate.parse(summary.getDay())).deviceId(UUID.fromString(summary.getDeviceId())).build();
            DeviceSummary deviceSummary = DeviceSummary.builder().deviceId(id.getDeviceId()).summaryDate(id.getSummaryDate()).maxTemperature(summary.getMaxTemp()).avgTemperature(summary.getAverageTemp()).minTemperature(summary.getMinTemp()).readingCount(summary.getCount()).build();
            DeviceSummary summarySaved = deviceSummaryService.save(deviceSummary);

            log.info("Data is saved to data base {} ", summarySaved.getDeviceId());
        } catch (Exception e) {
            log.info("Failed to save summary of {} with message {} ", summary.getDeviceId(), e.getMessage());
        }


    }

    private void createAlert(CreateIoTEvent reading) {
        log.info("ALERT:: {} -- {} ", reading.device_id(), reading.reading());
    }
}
