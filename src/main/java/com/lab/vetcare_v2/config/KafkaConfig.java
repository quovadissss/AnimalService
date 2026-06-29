package com.lab.vetcare_v2.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic symptomsReportedTopic() {
        return TopicBuilder.name("symptoms-reported").partitions(1).replicas(1).build();
    }

    @Bean
    public NewTopic recommendationsGeneratedTopic() {
        return TopicBuilder.name("recommendations-generated").partitions(1).replicas(1).build();
    }
}
