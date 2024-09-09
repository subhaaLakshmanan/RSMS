package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.MessageLog;
@Repository
public interface MessageLogRepository extends JpaRepository<MessageLog, Integer>{

}
