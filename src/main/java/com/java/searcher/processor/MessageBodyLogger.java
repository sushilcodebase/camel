package com.java.searcher.processor;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class MessageBodyLogger implements Processor {

	@Override
	public void process(Exchange exchange) throws Exception {
		logMessage(exchange.getMessage().getBody());
	}

	private void logMessage(final Object messageBody) {
		log.info("Gathered Superhero information: {}", messageBody);
	}

}