package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SubscriberRechargeLog;
@Repository
public interface SubscriberRechargeLogRepository extends JpaRepository<SubscriberRechargeLog, Long>{

}
