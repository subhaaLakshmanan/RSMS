package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.BoxUpdateHistory;
@Repository
public interface BoxUpdateHistoryRepository extends JpaRepository<BoxUpdateHistory, Integer> {

}
