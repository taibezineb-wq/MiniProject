package com.example.gestion_commandes.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ClientConsumer {

    @KafkaListener(topics = "client-events", groupId = "commande-group")
    public void consume(String message) {
        System.out.println(" Client reçu depuis Kafka : " + message);
    }
}

