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
	
	@Query(value = "select pm.* from payment_gateway_master pm,operator op where is_active=1 and op.payment_id=pm.id and operator_id=:operatorid", nativeQuery = true)
	PaymentGatewayMaster activePayment(int operatorid);
	
	@Query(value = "select pm.* from payment_gateway_master pm where gateway_name=:gatewayname", nativeQuery = true)
	PaymentGatewayMaster activePayment(String gatewayname);
}
