package com.example.kafkaProducer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producer")
public class ProducerController {

    @Autowired
    private KafkaProducerService producer;

    @GetMapping("/send")
    public String send(@RequestParam String msg) {

        producer.sendMessage(msg);
        return "Message sent";
    }
}
