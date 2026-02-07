package com.xenspire.reachout.dto;

import com.xenspire.reachout.entity.CommunicationMode;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReachHeaderDto {
  private CommunicationMode reachMode;
  private String reachContent;
  private String reachTime;
  // private Contact reachContactDetails;
}
