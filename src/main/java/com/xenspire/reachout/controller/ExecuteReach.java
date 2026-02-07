package com.xenspire.reachout.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.xenspire.reachout.dto.ReachExecutionDto;
import com.xenspire.reachout.dto.ReachHeaderDto;
import com.xenspire.reachout.entity.ReachTarget;
import com.xenspire.reachout.service.ReachExecutor;
import com.xenspire.reachout.service.ReachInitializer;
import com.xenspire.reachout.service.ReachProcessor;

@Controller
public class ExecuteReach {
  private static final Logger LOGGER =
            LoggerFactory.getLogger(ExecuteReach.class);

  @GetMapping("/testOutReach")
  public String requestMethodName() {
    LOGGER.info("Mayank Application Started Executing out Reach");

    ReachTarget target = new ReachTarget();
    target.setId(1L);
    target.setAge("10");
    executeOutReach(target);
    return "Hellow World";
  }

  @Autowired
  ReachInitializer reachInitializer;

  @Autowired
  ReachProcessor reachProcessor;

  @Autowired
  ReachExecutor reachExecutor;
  
  public void executeOutReach(ReachTarget target) {
    try {

      // Initialize Request / Prepare 
      ReachHeaderDto outreachHeader = reachInitializer.prepareReachHeader(target);

      
      // Processing 
      ReachExecutionDto reach  = reachProcessor.processReachHeader(outreachHeader);

      
      // Execution
      reachExecutor.execute(reach);
    } catch (Exception ex) {
      LOGGER.error("Exception Occured in executing OutReach.");
    }
    
  }
}
