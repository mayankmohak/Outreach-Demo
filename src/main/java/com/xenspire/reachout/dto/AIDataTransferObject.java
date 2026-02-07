package com.xenspire.reachout.dto;

import org.springframework.beans.factory.annotation.Value;

import com.xenspire.reachout.entity.CommunicationMode;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AIDataTransferObject {
  
  @Value("${AI_TOKEN}")
  private int token;
  @Value("${AI_API_KEY}")
  private String apiKey;
  
  private String promptForResponse;

  private String response;

  private CommunicationMode mode;

}
