package com.xenspire.reachout.helper;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.xenspire.reachout.dto.AIDataTransferObject;
import com.xenspire.reachout.dto.OpenAIDto;
import com.xenspire.reachout.entity.CommunicationMode;
import com.xenspire.reachout.entity.MapTargetCommunication;
import com.xenspire.reachout.service.AIService;

@Component
public class ReachInitializationHelper {

  @Autowired
  private AIService aiService;

  public AIDataTransferObject preparePromptForAICalls(List<MapTargetCommunication> targetCommunication) {
    AIDataTransferObject openAIDataTransferDto = new OpenAIDto();

    filterTargetCommunication(targetCommunication);

    CommunicationMode mode = decideModeOfCommunication(targetCommunication);

    openAIDataTransferDto.setMode(mode);

    aiService.populatePromptToRequest(openAIDataTransferDto, targetCommunication);

    return openAIDataTransferDto;
  }
  private void filterTargetCommunication(List<MapTargetCommunication> targetCommunication) {
    targetCommunication.stream().filter(targetComm -> {
      return (targetComm.getReachoutTime().isBefore(LocalDateTime.now()) && targetComm.getStatus().getName() == "new");
    })
        .collect(Collectors.toList());
  }

  

  private CommunicationMode decideModeOfCommunication(List<MapTargetCommunication> targetCommunication) {
    Optional<MapTargetCommunication> target = targetCommunication.stream()
        .max(Comparator.comparingInt(MapTargetCommunication::getPriority));

    if (target.isPresent())
      return target.get().getCommunicationMode();
    CommunicationMode mode = new CommunicationMode();
    mode.setCommunicationName("email");
    return mode;
  }
}
