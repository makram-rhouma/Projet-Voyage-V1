package com.voyages.matching.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class VoyageCreatedListener {
  private static final Logger log = LoggerFactory.getLogger(VoyageCreatedListener.class);

  @RabbitListener(queues = "matching.voyage.created")
  public void onVoyageCreated(Map<String,Object> evt){
    log.info("[matching] Received voyage.created: {}", evt);
    // TODO: compute embedding + index in pgvector, then precompute matches and emit events
  }
}
