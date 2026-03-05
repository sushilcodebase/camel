package com.java.camel.registry.processor;

import lombok.extern.slf4j.Slf4j;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class MessageBodyLogger implements Processor {
    private static final Logger log = LoggerFactory.getLogger(MessageBodyLogger.class);

    @Override
    public void process(Exchange exchange) throws Exception {
        logger(exchange.getMessage().getBody());
    }

    private void logger(final Object messageBody) {
        log.info("Polled Superhero information: {}", messageBody);
    }
}
