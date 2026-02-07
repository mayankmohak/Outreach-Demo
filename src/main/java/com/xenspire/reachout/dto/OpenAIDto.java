package com.xenspire.reachout.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OpenAIDto extends AIDataTransferObject {
  
  private String openAISpecificParameters;
  // Add other GPT Model parameters
}
