package com.xenspire.reachout.service.impl;

import org.springframework.stereotype.Service;

import com.xenspire.reachout.entity.MapTargetCommunication;
import com.xenspire.reachout.entity.ReachTarget;
import com.xenspire.reachout.entity.ReachTemplate;
import com.xenspire.reachout.service.TemplateResolver;

@Service
public class TemplateResolverImpl implements TemplateResolver {

  @Override
  public ReachTemplate generateReachTemplate(ReachTarget target) {
    ReachTemplate template = new ReachTemplate();

    

    return template;
  }

  @Override
  public MapTargetCommunication getCommunicationFortarget(ReachTarget target) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getCommunicationFortarget'");
  }
  
}
