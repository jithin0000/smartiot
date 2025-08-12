package org.jithin.mock;

import lombok.extern.slf4j.Slf4j;
import org.jithin.common.kafka.CreateIoTEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaProducerService {

    @Value("${app.kafka.topic-name}")
    private String topic;

    private  final KafkaTemplate<String, CreateIoTEvent> kafkaProducer;


    public KafkaProducerService(KafkaTemplate<String, CreateIoTEvent> kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    void send(CreateIoTEvent event)
    {
        try
        {
            this.kafkaProducer.send(topic,event.device_id(),event);
            log.info("successfully send message with key {} and value {} ", event.device_id(), event);
        }catch (Exception e)
        {
            log.error("Failed to send message from device {} : {}", event.device_id(), e.getMessage());
        }
    }
}
