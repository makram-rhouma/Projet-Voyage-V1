package com.voyages.invitation.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class VoyageCreatedListener {
  private static final Logger log = LoggerFactory.getLogger(VoyageCreatedListener.class);

  @RabbitListener(queues = "invitation.voyage.created")
  public void onVoyageCreated(Map<String,Object> evt){
    log.info("[invitation] Received voyage.created: {}", evt);
    // TODO: prepare invitations candidates once matches are available
  }
}
