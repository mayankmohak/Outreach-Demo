package com.xenspire.reachout.repository.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.xenspire.reachout.controller.ExecuteReach;
import com.xenspire.reachout.entity.MapTargetCommunication;
import com.xenspire.reachout.entity.ReachTarget;
import com.xenspire.reachout.repository.ReachRepository;

import io.micrometer.common.util.StringUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
public class ReachRepositoryImpl implements ReachRepository {

  private static final Logger LOGGER =
            LoggerFactory.getLogger(ReachRepositoryImpl.class);

  @PersistenceContext
  private EntityManager entityManager;

  @Override
  public List<MapTargetCommunication> getMapTargetCommunication(ReachTarget target) {
    List<MapTargetCommunication> list = new ArrayList<>();
    try {
      LOGGER.error("Started Executing Repository", list.size());
      String jpql = "SELECT mtcomm FROM MapTargetCommunication mtcomm"+
                    " WHERE ";
      
      if(target.getId()!=null)
        jpql += "reachTarget.id = :reachId";
      else {
        jpql += "reachTarget.name = :targetName AND reachTarget.emailId in (:targetEmails) reachTarget.phoneNumber in (:targetPhNumber) ";
      }

      jpql+= " ORDER BY reachoutTime , priority desc ";



      TypedQuery<MapTargetCommunication> query = entityManager.createQuery(jpql, MapTargetCommunication.class);
      if(target.getId()!=null)    
        query.setParameter("reachId", target.getId());
      else{
        query.setParameter("targetName", target.getName());
        query.setParameter("targetEmails", target.getEmailId());
        query.setParameter("targetPhNumber", target.getPhoneNumber());
      }
     
      list = query.getResultList();
      LOGGER.info("values Found "+list.size());
    } catch (Exception ex) {
      LOGGER.error("Exception occured in finding values of ",ex);
    }

    return list;
  }
  
  
}
