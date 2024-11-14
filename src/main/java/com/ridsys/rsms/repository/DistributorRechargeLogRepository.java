package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.DistributorRechargeLog;
@Repository
public interface DistributorRechargeLogRepository extends JpaRepository<DistributorRechargeLog, Integer>{

}
