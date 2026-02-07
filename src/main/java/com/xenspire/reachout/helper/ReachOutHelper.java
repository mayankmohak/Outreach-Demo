package com.xenspire.reachout.helper;

import org.springframework.stereotype.Component;

import com.xenspire.reachout.dto.AIDataTransferObject;
import com.xenspire.reachout.dto.ReachHeaderDto;
import com.xenspire.reachout.entity.ReachTarget;

@Component
public class ReachOutHelper {
  public ReachHeaderDto populateValuesInHeader(AIDataTransferObject aiDataTransferDto, ReachTarget target) {
    ReachHeaderDto reachHeader = new ReachHeaderDto();
    reachHeader.setReachContent(aiDataTransferDto.getResponse());

    reachHeader.setReachMode(aiDataTransferDto.getMode());
    
    return reachHeader;
  }
}
