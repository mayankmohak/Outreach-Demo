package com.xenspire.reachout.service;

import java.util.List;

import com.xenspire.reachout.dto.AIDataTransferObject;
import com.xenspire.reachout.entity.MapTargetCommunication;

public interface AIService {

  public void populatePromptToRequest(AIDataTransferObject dataTransferObject, List<MapTargetCommunication> communication );
  
  public void generateContentforTarget(AIDataTransferObject  dataTransferObject);
}
