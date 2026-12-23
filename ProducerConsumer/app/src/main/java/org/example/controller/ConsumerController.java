package org.example.controller;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import io.prometheus.client.Counter;


@Service
public class ConsumerController {
    private final Counter kafkaEventCounter;

    public ConsumerController(){
        kafkaEventCounter = Counter.build()
                .name("kafka_event_received_total")
                .help("Total number of Kafka received: ")
                .register();
    }

    @KafkaListener(topics = "testy", groupId = "metrics_consumer_group")
    public void listen(String eventData){
        System.out.println("Received event: " + eventData);
        kafkaEventCounter.inc();
    }
}
