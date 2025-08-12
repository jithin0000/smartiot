package org.jithin;

import org.jithin.common.kafka.CreateIoTEvent;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.support.converter.JsonMessageConverter;

@SpringBootApplication
public class CassandraWriterServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CassandraWriterServiceApplication.class,args);
    }


}