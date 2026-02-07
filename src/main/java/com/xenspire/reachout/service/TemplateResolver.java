package com.xenspire.reachout.service;

import com.xenspire.reachout.entity.MapTargetCommunication;
import com.xenspire.reachout.entity.ReachTarget;
import com.xenspire.reachout.entity.ReachTemplate;

public interface TemplateResolver {
  public ReachTemplate generateReachTemplate(ReachTarget target);

  public MapTargetCommunication getCommunicationFortarget(ReachTarget target);
}
