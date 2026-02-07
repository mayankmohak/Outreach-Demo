package com.xenspire.reachout.service.impl;

import org.springframework.stereotype.Service;

import com.xenspire.reachout.dto.ReachExecutionDto;
import com.xenspire.reachout.dto.ReachHeaderDto;
import com.xenspire.reachout.service.ReachProcessor;

@Service
public class ReachProcessorImpl implements ReachProcessor {

  @Override
  public ReachExecutionDto processReachHeader(ReachHeaderDto outreachHeader) {

    ReachExecutionDto execDto = new ReachExecutionDto();
    return execDto;
    // Logic to process request
    // like handling values
  }
  
}
