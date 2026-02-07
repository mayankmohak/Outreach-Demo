package com.xenspire.reachout.service;

import com.xenspire.reachout.dto.ReachExecutionDto;
import com.xenspire.reachout.dto.ReachHeaderDto;

public interface ReachProcessor {
  public ReachExecutionDto processReachHeader(ReachHeaderDto outreachHeader);
}
