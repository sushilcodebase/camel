package com.java.camel.registry.processor;

import com.java.camel.registry.entity.SuperHero;
import com.java.camel.registry.repository.SuperHeroRepository;
import lombok.RequiredArgsConstructor;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SuperHeroRegistryDatasourceProcessor implements Processor {

    private final SuperHeroRepository repository;
    @Override
    public void process(Exchange exchange) throws Exception {
        repository.save((SuperHero)exchange.getMessage().getBody());
    }
}
