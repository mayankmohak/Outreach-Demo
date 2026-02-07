package com.xenspire.reachout.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name  = "map_target_communication")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MapTargetCommunication {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @OneToOne
  @JoinColumn
  private ReachTarget reachTarget;

  @OneToOne
  @JoinColumn(nullable = false)
  private CommunicationMode communicationMode; // [linkedin , whatsapp, mail , call]

  private String communicationType; // formal / Informal

  @Column(nullable = false)
  private int priority;
  // higher priority value first

  @Column(nullable = false)
  private LocalDateTime reachoutTime;

  @OneToOne
  @JoinColumn
  private CommunicationTone communicationTone;

  @OneToOne
  @JoinColumn
  private Status status;

}
