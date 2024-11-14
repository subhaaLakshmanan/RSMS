package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.PaymentGatewayMaster;

@Repository
public interface PaymentGatewayMasterRepository extends JpaRepository<PaymentGatewayMaster, Long> {
	@Query(value = "select*from payment_gateway_master where is_active=true", nativeQuery = true)
	List<PaymentGatewayMaster> getAllPaymentgatewayList();

	@Query(nativeQuery = true)
	List<PaymentGatewayMaster> getPaymentGateWayList();
}
