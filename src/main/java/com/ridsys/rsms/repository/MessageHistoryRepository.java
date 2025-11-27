package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.MessageHistoryReporDTO;
import com.ridsys.rsms.models.MessageHistory;
import com.ridsys.rsms.service.TextMessageService;

import javax.transaction.Transactional;

@Repository
public interface MessageHistoryRepository extends JpaRepository<MessageHistory, Integer> {
	@Query(value = "select max(id) as id from message_history", nativeQuery = true)
	int getMaxId();

	@Query(value = "select*from message_history where id=:id", nativeQuery = true)
	MessageHistory getMessage(int id);

	@Modifying
	@Transactional
	@Query(value = "update message_history set delete_msg=1,delete_date=now() where castype =:castype", nativeQuery = true)
	int updateMessageBycastype(int castype);

	@Modifying
	@Transactional
	@Query(value = "update message_history set delete_msg=1,delete_date=now() where castype =:castype and intend_id = :intendid and intend_to =:intendto", nativeQuery = true)
	int updateForceMessage(String intendid, String intendto, int castype);

	@Modifying
	@Transactional
	@Query(value = "  update message_history set force_msg =:force,delete_msg=:delete,delete_date=now() where id =:id", nativeQuery = true)
	int updateMessageHistory(boolean force, boolean delete, int id);

	@Query(nativeQuery = true)
	List<MessageHistory> getLastTenList();

	@Query(nativeQuery = true)
	MessageHistory getById(int id);
	
	@Query(nativeQuery = true)
	MessageHistory getByForceactivelastrecord(String intendid);
	
	@Query(nativeQuery = true)
	List<MessageHistoryReporDTO> getMessageHistoryByFromdateTodate(String fromdate,String todate);
	
//	@Query(value="SELECT sm.mobile_no as mobileno,sp.expiry_date as expirydate,sm.casform_id as customerid,sm.customer_name as customername FROM smartcard_package AS sp JOIN subscriber_accounts AS sa ON sp.smartcard = sa.smartcard JOIN subscriber_mst AS sm ON sm.id = sa.sub_id WHERE sa.status = 1 AND sa.suspend_status = 0  AND DATE(sp.expiry_date) BETWEEN DATE(DATE_ADD(NOW(), INTERVAL -3 DAY)) AND DATE(DATE_ADD(NOW(), INTERVAL -1 DAY)) order by sp.expiry_date",nativeQuery = true)
//	List<TextMessageService> getTextmsg();
	@Query(value=" SELECT sm.mobile_no AS mobileno,sp.expiry_date AS expirydate, sm.casform_id AS customerid,sm.customer_name AS customername,DATEDIFF(sp.expiry_date, CURDATE()) AS days_left FROM smartcard_package AS sp JOIN subscriber_accounts AS sa ON sp.smartcard = sa.smartcard JOIN subscriber_mst AS sm ON sm.id = sa.sub_id WHERE sa.status = 1  AND sa.suspend_status = 0 AND DATEDIFF(sp.expiry_date, CURDATE()) IN (1,2,3) ORDER BY sp.expiry_date",nativeQuery = true)
	List<TextMessageService> getTextmsg();
	
//	@Query(value="SELECT sm.mobile_no as mobileno,sp.expiry_date as expirydate,sm.casform_id as customerid,sm.customer_name as customername FROM smartcard_package AS sp JOIN subscriber_accounts AS sa ON sp.smartcard = sa.smartcard JOIN subscriber_mst AS sm ON sm.id = sa.sub_id join operator op on op.operator_id=sm.operator_id WHERE sa.status = 1 AND sa.suspend_status = 0 and op.issms_service=1 and DATE(sp.expiry_date) = DATE(DATE_ADD(NOW(), INTERVAL 1 DAY))",nativeQuery = true)
//	List<TextMessageService> getOneDayExpiryPinksms();
	@Query(value="SELECT sm.mobile_no as mobileno,sp.expiry_date as expirydate,sm.casform_id as customerid,sm.customer_name as customername FROM smartcard_package AS sp JOIN subscriber_accounts AS sa ON sp.smartcard = sa.smartcard JOIN subscriber_mst AS sm ON sm.id = sa.sub_id join operator op on op.operator_id=sm.operator_id WHERE sa.status = 1 AND sa.suspend_status = 0 and op.issms_service=1 and DATE(sp.expiry_date) = DATE(DATE_ADD(NOW(), INTERVAL 1 DAY))",nativeQuery = true)
	List<TextMessageService> getOneDayExpiryPinksms();
	
	
}
