package com.xenspire.reachout.service.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.xenspire.reachout.dto.AIDataTransferObject;
import com.xenspire.reachout.entity.MapTargetCommunication;
import com.xenspire.reachout.exception.AIException;
import com.xenspire.reachout.service.AIService;

@Service
public class OpenAIServiceImpl implements AIService {
  
  @Override
  public void generateContentforTarget(AIDataTransferObject  dataTransferObject) {
    
    // Do AI magical stuffs
    try {
      
      
      prepareOpenAIContext();


      

      establishConnection();
      

      // To be implemented in Repoitory layer
      // Call OpenAI 
      makeAIAPICall();

    }catch (AIException ex) {
      System.out.println("Excetion in calling AI" + ex);
    } catch (Exception ex) {
      System.out.println("Excetion" + ex);
    }
    
    String body = "this is body with which you can reach to person he will help you";

    dataTransferObject.setResponse(body);
  }

  
  @Override
  public void populatePromptToRequest(AIDataTransferObject dataTransferObject, List<MapTargetCommunication> targetCommunication ) {
    // writelogic to generate prompt based on
    // communication.getCommunicationTone()
    // communication.getCommunicationType()
    // communication.getPriority()
    // communication.getReachTarget().getName()
    // communication.getReachTarget().getFkLanguage();

    // this need to be configurable
    // choosing prompt can be customized
    String mode = targetCommunication.stream()
    .map(comm -> comm.getCommunicationMode().getCommunicationName())
    .collect(Collectors.joining(","));
    String prompt = "I want to react out to person for a business communication over " +mode+ "prepare a formal message";
    dataTransferObject.setPromptForResponse(prompt);
  }
  
  
  private void prepareOpenAIContext() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'prepareOpenAIContext'");
  }
  
  private void establishConnection() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'establishConnection'");
  }
  
  private void makeAIAPICall() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'makeAPICall'");
  }


}

