package com.example.spring_boot_study_hub.Controller;

import com.example.spring_boot_study_hub.Dto.User;
import com.example.spring_boot_study_hub.Producer.RabbitMQProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/message/")
public class MessageController {

    private RabbitMQProducer producer;

    public MessageController(RabbitMQProducer producer) {
        this.producer = producer;
    }

    @PostMapping("sendMessage")
    private ResponseEntity<String> sendMessage(@RequestParam("message") String message){
        producer.sendMessage(message);
        return ResponseEntity.ok("Message sent to producer");
    }

    @PostMapping("sendJsonMessage")
    private ResponseEntity<String> sendJsonMessage(@RequestBody User user){
        producer.sendJsonMessage(user);
        return ResponseEntity.ok("Json Message sent to producer : " + user.getName());
    }
}
