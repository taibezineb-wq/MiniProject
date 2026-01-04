package com.example.gestion_commandes.kafka;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ClientProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public ClientProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendClient(String message) {
        kafkaTemplate.send("client-events", message);
    }
}

