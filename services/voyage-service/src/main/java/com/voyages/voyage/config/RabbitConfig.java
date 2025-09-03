package com.voyages.voyage.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
  public static final String EXCHANGE = "voyages.exchange";
  public static final String ROUTING_VOYAGE_CREATED = "voyage.created";

  @Bean
  public DirectExchange voyagesExchange(){
    return new DirectExchange(EXCHANGE, true, false);
  }

  @Bean
  public Queue voyageCreatedQueueMatching(){
    return QueueBuilder.durable("matching.voyage.created").build();
  }

  @Bean
  public Binding bindCreatedToMatching(Queue voyageCreatedQueueMatching, DirectExchange voyagesExchange){
    return BindingBuilder.bind(voyageCreatedQueueMatching).to(voyagesExchange).with(ROUTING_VOYAGE_CREATED);
  }

  @Bean
  public Queue voyageCreatedQueueInvitations(){
    return QueueBuilder.durable("invitation.voyage.created").build();
  }

  @Bean
  public Binding bindCreatedToInvitations(Queue voyageCreatedQueueInvitations, DirectExchange voyagesExchange){
    return BindingBuilder.bind(voyageCreatedQueueInvitations).to(voyagesExchange).with(ROUTING_VOYAGE_CREATED);
  }
}
