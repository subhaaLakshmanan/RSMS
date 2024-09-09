package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.OtaLog;
@Repository
public interface OtaLogRepository extends JpaRepository<OtaLog, Integer> {

}
