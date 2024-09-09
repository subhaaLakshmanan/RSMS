package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.SmartcardDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.models.SubscriberAccounts;

import jakarta.annotation.Resource;
import jakarta.transaction.Transactional;

@Repository
public interface SubscriberAccountsRepository extends JpaRepository<SubscriberAccounts, Integer> {
	@Query(value = "select pin from subscriber_accounts where smartcard=:smartcard", nativeQuery = true)
	String getPinBySmartcard(String smartcard);

	@Query(value = "select sm.operator_id  as opid from subscriber_accounts  as sa ,subscriber_mst as sm where sa.smartcard = :smartcard and sa.sub_id=sm.id", nativeQuery = true)
	int getOperatoridBySmartcard(String smartcard);

	@Query(value = "select customerid from subscriber_accounts where smartcard = :smartcard", nativeQuery = true)
	String getcustomeridBySmartcard(String smartcard);

	@Query(value = "select count(smartcard) as count from subscriber_accounts where smartcard =:smartcard", nativeQuery = true)
	int getcountBySmartcard(String smartcard);

	@Query(value = "select count(smartcard) as count from subscriber_accounts where  isblock_box=false and (smartcard=:smartcard or boxid=:boxid)", nativeQuery = true)
	int getcountBySmartcardBoxid(String smartcard, String boxid);

	@Query(value = "select count(id) as count from subscriber_accounts where boxid =:boxid", nativeQuery = true)
	int getcountByBoxid(String boxid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set isactive = :isactive where smartcard=:smartcard", nativeQuery = true)
	int updateIsactive(String smartcard, boolean isactive);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set status = 1,activation_date = now() where smartcard =:smartcard", nativeQuery = true)
	int update_subscriber_accounts_activation(String smartcard);
	
	@Modifying
	@Transactional
	@Query(value="update subscriber_accounts set  day_per_view=:dayperview,card_balance =:balance,expiry_Date=:expirydate,updated_date=now(),current_product_list=:productlist  where smartcard =:smartcard",nativeQuery = true)
	int update_subscriber_accounts_activation(double dayperview,double balance,String expirydate,String productlist,String smartcard);

	@Query(nativeQuery = true)
	SubscriberAccounts getBySmartcard(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "delete from subscriber_accounts where smartcard =:smartcard", nativeQuery = true)
	int updatereplacestatus(String smartcard);

	@Query(value = "select count(smartcard) as count from subscriber_accounts where smartcard=:smartcard and status=0 and suspend_status=0 and isblock_box=0", nativeQuery = true)
	int checksmartcardnew(String smartcard);

	@Query(value = "select count(id) as count from subscriber_accounts where smartcard=:smartcard and status=0", nativeQuery = true)
	int checkSmartcardStatus(String smartcard);

	@Query(value = "SELECT s.status FROM subscriber_accounts s WHERE s.smartcard = :smartcard", nativeQuery = true)
	int getStatusBySmartcard(String smartcard);
	
	@Query(nativeQuery = true) // for new status
	SubscriberAccountsDTO getCardDetailNewStatus(String smartcard);
	
	@Query(nativeQuery = true) // active status
	SubscriberAccountsDTO getCardDetailStatus(String smartcard);
	
	@Query(value = "SELECT castype FROM subscriber_accounts WHERE smartcard=:smartcard", nativeQuery = true)
	int findByCastype(String smartcard);
	
	SubscriberAccounts findBySmartcard(String smartcard);
	
	@Query(value="select op.operator_name as operatorname from smartcard_allocation sa,operator op where op.operator_id=sa.operator_id and sa.smartcard=:smartcard", nativeQuery = true)
	String getOperatorName(String smartcard);
	
	@Query(value="select count(smartcard) as count from subscriber_accounts where smartcard=:smartcard and status=1 and suspend_status=0 and isblock_box=0",nativeQuery = true)
	int checksmartcard(String smartcard);
	
	@Query(nativeQuery = true)
	List<SmartcardDTO>getSmartcardListBySubId(int subid);
	
	@Query(nativeQuery = true)
	List<SubscriberAccountsDTO>getSearchDetailsForAll(String searchname);
	
	@Query(nativeQuery = true)
	List<SubscriberAccountsDTO>getSearchDetailsForReception(String searchname);
	
	@Query(value="select isblock_box from subscriber_accounts where smartcard = :smartcard",nativeQuery = true)
	boolean checkIsblockSmartcard(String smartcard);

}
