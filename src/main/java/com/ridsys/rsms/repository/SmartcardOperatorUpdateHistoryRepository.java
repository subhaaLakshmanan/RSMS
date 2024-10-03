package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SmartcardOperatorUpdateHistory;
@Repository
public interface SmartcardOperatorUpdateHistoryRepository extends JpaRepository<SmartcardOperatorUpdateHistory, Integer>{

}
