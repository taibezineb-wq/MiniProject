package com.example.gestion_commandes.controller;
import com.example.gestion_commandes.kafka.ClientProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private final ClientProducer producer;

    public KafkaController(ClientProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/client")
    public ResponseEntity<String> sendClient(@RequestBody String message) {
        producer.sendClient(message);
        return ResponseEntity.ok("Client envoyé à Kafka");
    }
}

