package com.java.camel.registry.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "com.kafka.camel")
public class KafkaConfigurationProperties {
    private String topicName;
}
