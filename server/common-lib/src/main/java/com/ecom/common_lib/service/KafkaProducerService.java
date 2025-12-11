package com.ecom.common_lib.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

// Không sử dụng @Service để tránh việc tự động cấu hình khi không cần thiết
public class KafkaProducerService {

    private static final Logger log = LoggerFactory.getLogger(KafkaProducerService.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Gửi message asynchronous (bất đồng bộ)
     */
    public void sendMessage(String topic, String key, Object message) {
        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topic, key, message);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                log.debug("Sent message to topic: {} with offset: {}", topic, result.getRecordMetadata().offset());
            } else {
                log.error("Unable to send message to topic: {} due to: {}", topic, ex.getMessage(), ex);
            }
        });
    }

    /**
     * Gửi message không cần Key (Key sẽ là null)
     */
    public void sendMessage(String topic, Object message) {
        this.sendMessage(topic, null, message);
    }
}