package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SmartcardDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.models.SubscriberAccounts;

import javax.annotation.Resource;
import javax.transaction.Transactional;

@Repository
public interface SubscriberAccountsRepository extends JpaRepository<SubscriberAccounts, Integer> {
	@Query(value = "select pin from subscriber_accounts where smartcard=:smartcard", nativeQuery = true)
	String getPinBySmartcard(String smartcard);

	@Query(value = "select sm.operator_id  as opid from subscriber_accounts  as sa ,subscriber_mst as sm where sa.smartcard = :smartcard and sa.sub_id=sm.id", nativeQuery = true)
	int getOperatoridBySmartcard(String smartcard);

	@Query(value = "select customerid from subscriber_accounts where smartcard = :smartcard", nativeQuery = true)
	String getcustomeridBySmartcard(String smartcard);

	@Query(value = "select boxid from subscriber_accounts where sub_id=:subid", nativeQuery = true)
	String getBoxIdBySubid(int subid);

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
	@Query(value = "update subscriber_accounts set  day_per_view=:dayperview,card_balance =:balance,expiry_Date=:expirydate,updated_date=now(),current_product_list=:productlist,last_recharge_amount=:balance  where smartcard =:smartcard", nativeQuery = true)
	int update_subscriber_accounts_activation(double dayperview, double balance, String expirydate, String productlist,
			String smartcard);

	@Query(nativeQuery = true)
	SubscriberAccounts getBySmartcard(String smartcard);

	@Query(nativeQuery = true)
	SubscriberAccounts getByBoxid(String boxid);

//	@Modifying
//	@Transactional
//	@Query(value = "delete from subscriber_accounts where smartcard =:smartcard", nativeQuery = true)
//	int updatereplacestatus(String smartcard);

	@Query(value = "select count(smartcard) as count from subscriber_accounts where smartcard=:smartcard and status=0 and suspend_status=0 and isblock_box=0", nativeQuery = true)
	int checksmartcardnew(String smartcard);

	@Query(value = "select count(id) as count from subscriber_accounts where smartcard=:smartcard and status=0", nativeQuery = true)
	Integer checkSmartcardStatus(String smartcard);

	@Query(value = "SELECT s.status FROM subscriber_accounts s WHERE s.smartcard = :smartcard", nativeQuery = true)
	Integer getStatusBySmartcard(String smartcard);

	@Query(nativeQuery = true) // for new status
	SubscriberAccountsDTO getCardDetailNewStatus(String smartcard);

	@Query(nativeQuery = true) // active status
	SubscriberAccountsDTO getCardDetailStatus(String smartcard);

	@Query(value = "SELECT castype FROM subscriber_accounts WHERE smartcard=:smartcard", nativeQuery = true)
	int findByCastype(String smartcard);

	SubscriberAccounts findBySmartcard(String smartcard);

	@Query(value = "select count(smartcard) as count from subscriber_accounts where smartcard=:smartcard and status=1 and suspend_status=0 and isblock_box=0", nativeQuery = true)
	Integer checksmartcard(String smartcard);

//	@Query(nativeQuery = true)
//	List<SmartcardDTO> getSmartcardListBySubId(int subid);

	@Query(nativeQuery = true)
	List<SmartcardDTO> getSmartcardListForNewSubBySubId(int subid);

	@Query(nativeQuery = true)
	List<SubscriberAccountsDTO> getSearchDetailsForAll(String searchname);

	@Query(nativeQuery = true)
	List<SubscriberAccountsDTO> getSearchDetailsForReception(String searchname);

	@Query(nativeQuery = true)
	List<SubscriberAccountsDTO> getSearchDetailsForAll1(String searchname);

	@Query(nativeQuery = true)
	List<SubscriberAccountsDTO> getSearchDetailsForReception1(String searchname);

	@Query(value = "select isblock_box from subscriber_accounts where smartcard = :smartcard", nativeQuery = true)
	Boolean checkIsblockSmartcard(String smartcard);

	@Query(value = "select isblock_box from subscriber_accounts where boxid=:boxid", nativeQuery = true)
	Boolean checkIsblockBoxId(String boxid);

	@Query(nativeQuery = true)
	SubscriberAccounts getDummyAreaBySmartcard(String smartcard);

	@Query(value = "SELECT sa.*, cm.cas_name FROM subscriber_accounts sa JOIN cas_master cm ON sa.castype = cm.id WHERE sa.sub_id = :subid  AND sa.isblock_box = false AND sa.isactive = true  AND (sa.status = 1 OR sa.status = 2)", nativeQuery = true)
	List<SubscriberAccounts> getallSmartcardBySubIdStatus(int subid);

	@Query(value = "SELECT sa.*, cm.cas_name FROM subscriber_accounts sa JOIN cas_master cm ON sa.castype = cm.id WHERE sa.sub_id = :subid", nativeQuery = true)
	List<SubscriberAccounts> getallSmartcardBySubId(int subid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set  sub_id=:subid,updated_date=now() where smartcard =:smartcard", nativeQuery = true)
	int updateSubscriberAccountsSubid(int subid, String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set status = 2,deactivation_date = now() where smartcard =:smartcard", nativeQuery = true)
	int update_subscriber_accounts_deactivation(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set isblock_box =true,updated_date=now(),status=2 where smartcard=:smartcard", nativeQuery = true)
	int UpdateIsblcok(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set pin = :pin,updated_date=now() where smartcard=:smartcard", nativeQuery = true)
	int UpdatePinNumber(String smartcard, String pin);

	@Query(value = "select sub_id from subscriber_accounts where boxid=:boxid", nativeQuery = true)
	Integer getSubIdByBoxid(String boxid);

	@Query(value = "select sub_id from subscriber_accounts where smartcard=:boxid", nativeQuery = true)
	Integer getSubIdBySmartcard(String boxid);

	@Query(value = "select subscriber_accounts.smartcard as smartcard from subscriber_accounts,subscriber_mst where sub_id=:subid  and subscriber_accounts.sub_id=subscriber_mst.id", nativeQuery = true)
	List<String> getSMARTCARDByLCO(int subid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set  boxid=:newboxid ,updated_date = now() where smartcard=:smartcard and boxid=:oldboxid", nativeQuery = true)
	int ReplaceBoxId(String newboxid, String smartcard, String oldboxid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set  day_per_view=:dayperview,card_balance =:balance,expiry_Date=:expirydate,updated_date=now(),current_product_list=:productlist,suspend_status=1,suspend_date=now()    where smartcard =:smartcard", nativeQuery = true)
	int update_subscriber_accounts_suspend(double dayperview, double balance, String expirydate, String productlist,
			String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set  day_per_view=:dayperview,card_balance =:balance,expiry_Date=:expirydate,updated_date=now(),current_product_list=:productlist,suspend_status=0,resume_date=now() where smartcard =:smartcard", nativeQuery = true)
	int update_subscriber_accounts_resume(double dayperview, double balance, String expirydate, String productlist,
			String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set status = 1,reactivation_date = now() where smartcard =:smartcard", nativeQuery = true)
	int update_subscriber_accounts_reactivation(String smartcard);

	@Query(value = "SELECT subscriber_accounts.smartcard FROM subscriber_accounts JOIN subscriber_mst ON subscriber_accounts.sub_id = subscriber_mst.id WHERE subscriber_accounts.sub_id = :subid", nativeQuery = true)
	List<String> getSmartcardlistBySubid(int subid);

	@Query(value = "select castype from subscriber_accounts where sub_id=:subid order by id desc limit 1", nativeQuery = true)
	Integer getCastypeBysubId(int subid);

	@Query(nativeQuery = true)
	List<SubscriberAccounts> getSubaccountsDetailsBySubid(int subid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set smartcard=NULL,updated_date = now(),status=0 where smartcard=:smartcard and  boxid=:boxid", nativeQuery = true)
	Integer UpdateUnpairsmartcardSubscriberAccounts(String smartcard, String boxid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set boxid=NULL,updated_date = now(),status=0 where smartcard=:smartcard and  boxid=:boxid", nativeQuery = true)
	Integer UpdateUnpairBoxidSubscriberAccounts(String smartcard, String boxid);

	@Modifying
	@Transactional
	@Query(value = "delete from subscriber_accounts where smartcard=:smartcard", nativeQuery = true)
	Integer DeleteSmartcardInSubscriberAccoutns(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set  smartcard=:smartcard ,updated_date = now() where boxid=:boxid", nativeQuery = true)
	Integer ReplaceSmartcardInSubscriberAccounts(String smartcard, String boxid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set  boxid=:boxid ,updated_date = now() where smartcard=:smartcard", nativeQuery = true)
	Integer ReplaceBoxidInSubscriberAccounts(String smartcard, String boxid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set is_recuring =:isrecuring,recurring_date=now() where smartcard =:smartcard", nativeQuery = true)
	Integer UpdateIsrecuringSubscriberAccounts(String smartcard, boolean isrecuring);

	@Query(value = "select count(id) as count from subscriber_mst where balance >= :customeramount and id=:subid", nativeQuery = true)
	Integer CheckSubscriberBalanceforUpdation(int subid, double customeramount);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_accounts set bill_balance=:amount where smartcard =:smartcard", nativeQuery = true)
	int updatebill_balance(String smartcard, double amount);

	@Query(value = "select bill_balance from subscriber_accounts where smartcard=:smartcard", nativeQuery = true)
	BigDecimal getBillBalance(String smartcard);

}
