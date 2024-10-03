package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.RetailerRechargeLog;

@Repository
public interface RetailerRechargeLogRepository extends JpaRepository<RetailerRechargeLog, Integer> {
	@Query(value = "select * from retailer_recharge_log where  WHERE  retailer_id=:operatorid and smartcard=:smartcard and product_id=:packageid order by id desc limit 1", nativeQuery = true)
	RetailerRechargeLog getbysmartcard_package(String smartcard, int operatorid, int packageid);
}
