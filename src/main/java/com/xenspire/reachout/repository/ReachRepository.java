package com.xenspire.reachout.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.xenspire.reachout.dto.AIDataTransferObject;
import com.xenspire.reachout.entity.MapTargetCommunication;
import com.xenspire.reachout.entity.ReachTarget;


public interface ReachRepository {
  public List<MapTargetCommunication> getMapTargetCommunication(ReachTarget target);
}

