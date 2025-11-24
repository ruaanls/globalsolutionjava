package br.com.fiap.globalsolution.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig
{
    @Value("applications-submitted")
    private String topic1Name;

    @Bean
    public NewTopic produtoscompradosTopic() {
        return TopicBuilder
                .name(topic1Name)
                .partitions(1)
                .replicas(1)
                .build();
    }


}
