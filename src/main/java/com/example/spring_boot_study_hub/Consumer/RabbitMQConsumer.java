package com.example.spring_boot_study_hub.Consumer;

import com.example.spring_boot_study_hub.Dto.User;
import com.example.spring_boot_study_hub.Producer.RabbitMQProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQProducer.class);

    @RabbitListener(queues = ("${rabbitmq.queue.name}"))
    private void messageConsumer(String message){
        LOGGER.info(String.format("Received message %s",message));
    }

    @RabbitListener(queues = ("${rabbitmq.json-queue.name}"))
    private void jsonMessageConsumer(User user){
        LOGGER.info(String.format("Received json message user id - %s", user.getId()));
    }
}
