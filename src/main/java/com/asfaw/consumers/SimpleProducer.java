package com.asfaw.consumers;

import org.apache.kafka.clients.producer.*;

import java.util.Properties;

public class SimpleProducer {
    public static void main(String[] args) {
        Properties props = new Properties();
        props.put("bootstrap.servers", "localhost:9092");
        props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");

        Producer<String, String> producer = new KafkaProducer<>(props);

        try {
            for (int i = 1; i <= 5; i++) {
                String message = "Message " + i;
                producer.send(new ProducerRecord<>("demo-topic", Integer.toString(i), message));
                System.out.println("Sent: " + message);
            }
        } finally {
            producer.close();
        }
    }
}

