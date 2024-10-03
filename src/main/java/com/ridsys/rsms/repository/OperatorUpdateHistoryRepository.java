package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.OperatorUpdateHistory;
@Repository
public interface OperatorUpdateHistoryRepository extends JpaRepository<OperatorUpdateHistory, Integer> {

}
