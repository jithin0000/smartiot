package org.jithin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MockIotDataApplication {
    public static void main(String[] args) {

        SpringApplication.run(MockIotDataApplication.class,args);
    }
}