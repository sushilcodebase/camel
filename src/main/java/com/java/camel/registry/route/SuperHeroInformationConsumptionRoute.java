package com.java.camel.registry.route;

import com.java.camel.registry.config.KafkaConfigurationProperties;
import com.java.camel.registry.entity.SuperHero;
import com.java.camel.registry.processor.MessageBodyLogger;
import com.java.camel.registry.processor.SuperHeroRegistryDatasourceProcessor;
import com.java.camel.registry.utility.JsonDataFormatter;
import lombok.RequiredArgsConstructor;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@EnableConfigurationProperties(value = KafkaConfigurationProperties.class)
@RequiredArgsConstructor
public class SuperHeroInformationConsumptionRoute extends RouteBuilder {

    private final KafkaConfigurationProperties kafkaConfiguration;
    private final MessageBodyLogger messageBodyLogger;
    private final SuperHeroRegistryDatasourceProcessor superHeroRegistryDatasourceProcessor;

    @Override
    public void configure() throws Exception {
        from("kafka:" + kafkaConfiguration.getTopicName())
                .unmarshal(JsonDataFormatter.get(SuperHero.class))
                .routeId("super-hero-information-consumption-route")
                .log("Received Superhero information: ${body}")
                .process(messageBodyLogger)
                .process(superHeroRegistryDatasourceProcessor).end();
    }
}
