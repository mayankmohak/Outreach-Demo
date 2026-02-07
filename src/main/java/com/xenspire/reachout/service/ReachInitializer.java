package com.xenspire.reachout.service;

import com.xenspire.reachout.dto.ReachHeaderDto;
import com.xenspire.reachout.entity.ReachTarget;

public interface ReachInitializer {

  public ReachHeaderDto prepareReachHeader(ReachTarget target);
}
