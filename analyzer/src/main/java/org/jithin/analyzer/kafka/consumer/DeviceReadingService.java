package org.jithin.analyzer.kafka.consumer;


import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KStream;
import org.jithin.common.kafka.CreateIoTEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.support.serializer.JsonSerde;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Slf4j
public class DeviceReadingService {

    @Bean
    public KStream<String, CreateIoTEvent> consume(StreamsBuilder streamsBuilder)
    {
        JsonSerde<CreateIoTEvent> payload = new JsonSerde<>(CreateIoTEvent.class);

        KStream<String, CreateIoTEvent> messageStream = streamsBuilder
                .stream("iot-data", Consumed.with(Serdes.String(), new JsonSerde<>(CreateIoTEvent.class)));

        messageStream.filter((key,reading)-> reading.reading() > 30.0f)
                .foreach((key,reading)-> createAlert(reading));
        return  messageStream;

    }

    private void createAlert(CreateIoTEvent reading) {
        log.info("ALERT:: {} -- {} ",reading.device_id(), reading.reading());
    }
}
