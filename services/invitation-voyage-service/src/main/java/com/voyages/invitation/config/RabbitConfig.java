package com.voyages.invitation.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
  @Bean
  public Queue invitationVoyageCreated(){
    return QueueBuilder.durable("invitation.voyage.created").build();
  }
}
