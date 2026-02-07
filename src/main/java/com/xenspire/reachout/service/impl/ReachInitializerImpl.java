package com.xenspire.reachout.service.impl;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.xenspire.reachout.controller.ExecuteReach;
import com.xenspire.reachout.dto.AIDataTransferObject;
import com.xenspire.reachout.dto.ClaudeAIDto;
import com.xenspire.reachout.dto.OpenAIDto;
import com.xenspire.reachout.dto.ReachHeaderDto;
import com.xenspire.reachout.entity.CommunicationMode;
import com.xenspire.reachout.entity.MapTargetCommunication;
import com.xenspire.reachout.entity.ReachTarget;
import com.xenspire.reachout.entity.ReachTemplate;
import com.xenspire.reachout.helper.ReachInitializationHelper;
import com.xenspire.reachout.helper.ReachOutHelper;
import com.xenspire.reachout.repository.ReachRepository;
import com.xenspire.reachout.service.AIService;
import com.xenspire.reachout.service.ReachInitializer;

@Service
public class ReachInitializerImpl implements ReachInitializer {

  private static final Logger LOGGER =
            LoggerFactory.getLogger(ReachInitializerImpl.class);

  @Autowired
  private ReachRepository reachRepository;

  @Autowired
  ReachOutHelper reachOutHelper;

  @Autowired
  private AIService aiService;

  @Autowired
  private ReachInitializationHelper reachInitializationHelper;

  private ReachTemplate generateReachTemplate(ReachTarget target) {
    ReachTemplate template = new ReachTemplate();

    return template;
  }

  @Override
  public ReachHeaderDto prepareReachHeader(ReachTarget target) {
    ReachHeaderDto reachHeader = new ReachHeaderDto();
    try {
      // get mapping which will decide comm for target
      List<MapTargetCommunication> targetCommunication = reachRepository.getMapTargetCommunication(target);

      AIDataTransferObject openAIDataTransferDto = reachInitializationHelper.preparePromptForAICalls(targetCommunication);

      // prepare
      // prepare all communications
      // - make OpenAI calls for content to approch
      aiService.generateContentforTarget(openAIDataTransferDto);

      // prepare Headerfor execution
      reachHeader = reachOutHelper.populateValuesInHeader(openAIDataTransferDto, target);
    } catch (Exception ex) {
      LOGGER.error("Exception in prepare ReachHeader", ex);
    }

    return reachHeader;
  }

  

}
