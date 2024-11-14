package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SmartcardBillPayment;

@Repository
public interface SmartcardBillPaymentRepository extends JpaRepository<SmartcardBillPayment, Long> {
	@Query(value = "select date(DATE_ADD(expiry_date,INTERVAL 1 DAY)) as expirydate from smartcard_bill_payment where smartcard=:smartcard order by id desc limit 1", nativeQuery = true)
	String getoldexpirydatebysmartcard(String smartcard);
}
