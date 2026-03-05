package com.java.searcher.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Data;

@Data
@ConfigurationProperties(prefix = "com.kafka.camel")
public class KafkaConfigurationProperties {

	private String topicName;
	private DeadLetter deadLetter = new DeadLetter();

	@Data
	@ConfigurationProperties(prefix = "com.kafka.camel.deadLetter")
	public class DeadLetter {
		private String topicName;
		private Integer retries;
		/***
		 * Delay between messages that fail to publish in milliseconds
		 */
		private Long delay;

	}

}