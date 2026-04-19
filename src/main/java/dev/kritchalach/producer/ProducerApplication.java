package dev.kritchalach.producer;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProducerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProducerApplication.class, args);
    }

    @Bean
    public ApplicationRunner runner(UnitPriceProducer producer) {
        return args -> {
            UnitPriceDefinedEvent event = new UnitPriceDefinedEvent(
                    "UNIT-001",
                    "PROJ-BKK-01",
                    "The Bangkok Residence",
                    3500000.00,
                    45.5
            );
            producer.publish(event);
        };
    }
}
