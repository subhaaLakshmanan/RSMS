package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.PaymentChannelRechargeHistory;
@Repository
public interface PaymentChannelRechargeHistoryRepository extends JpaRepository<PaymentChannelRechargeHistory, Long>{

}
