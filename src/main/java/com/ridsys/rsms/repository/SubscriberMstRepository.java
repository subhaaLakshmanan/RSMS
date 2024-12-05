package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AreaChangeDTO;
import com.ridsys.rsms.DTO.LcoChangeDTO;
import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberDTO;
import com.ridsys.rsms.models.SubscriberMst;

import javax.transaction.Transactional;

@Repository
public interface SubscriberMstRepository extends JpaRepository<SubscriberMst, Integer> {
	int findAreaIdById(int id);

	double findLcoCommissionById(int id);

	@Query(value = "select count(id) as count from subscriber_mst where email=:email", nativeQuery = true)
	int getCountByEmail(String email);

	@Query(value = "select count(id) as count from subscriber_mst where mobile_no=:mobile", nativeQuery = true)
	int getCountByMobile(String mobile);
	
	@Query(value="select count(id) as count from subscriber_mst where area_id=:areaid",nativeQuery = true)
	Integer getCountByAreaId(int areaid);
	
	@Query(value="select count(id) as count from subscriber_mst where street_id=:streetid",nativeQuery = true)
	Integer getCountByStreetId(int streetid);
	
	@Query(value="select count(id) as count from subscriber_mst where address_proof_type_id=:addressproofid",nativeQuery = true)
	Integer getCountByAddressProofId(int addressproofid);
	
	@Query(value="select count(id) as count from subscriber_mst where id_proof_type_id=:idproofid",nativeQuery = true)
	Integer getCountByIdProofId(int idproofid);

	@Query(value = "select count(id) as count from subscriber_mst where id_proof=:idproof", nativeQuery = true)
	int getCountByIdProof(String idproof);

	@Query(value = "select count(id) as count from subscriber_mst where address_proof=:addressproof", nativeQuery = true)
	int getCountByAddressProof(String addressproof);

	@Query(value = " select max(id)  as id from subscriber_mst", nativeQuery = true)
	int getMaxSubId();

	@Query(value = "select count(id) as count from subscriber_mst where casform_id=:casformno", nativeQuery = true)
	int getCountByCasform(String casformno);

	@Query(nativeQuery = true)
	List<SubscriberMst> getNewSubscriberListReception();

	@Query(nativeQuery = true)
	List<SubscriberMst> getNewSubscriberListAll();

	@Query(value = "select*from subscriber_mst", nativeQuery = true)
	List<SubscriberMst> getSubscriberlist();

	@Query(nativeQuery = true)
	List<SubscriberMst> getActiveSubscriberListReception();

	@Query(nativeQuery = true)
	List<SubscriberMst> getActiveSubscriberListAll();

	@Query(nativeQuery = true)
	List<SubscriberMst> getDeactiveSubscriberListReception();

	@Query(nativeQuery = true)
	List<SubscriberMst> getDeactiveSubscriberListAll();

	@Query(nativeQuery = true)
	List<SubscriberMst> getSuspendSubscriberListReception();

	@Query(nativeQuery = true)
	List<SubscriberMst> getSuspendSubscriberListAll();

	@Query(nativeQuery = true)
	List<SubscriberMst> getBlockSubscriberListReception();

	@Query(nativeQuery = true)
	List<SubscriberMst> getBlockSubscriebrListAll();

	@Query(nativeQuery = true)
	List<SubscriberMst> getSublistByOperatorid(int opid);

	@Query(nativeQuery = true)
	SubscriberMst getSubById(int subid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_mst set user_name=:username , password=:password  where id=:id", nativeQuery = true)
	int updateUsernamePassword(String username, String password, int id);

	@Query(value = "select id from subscriber_mst where mobile_no=:mobileno", nativeQuery = true)
	int getSubIdByMobileno(String mobileno);

	@Query(nativeQuery = true)
	SubscriberDTO getSubDetailsBySubId(int subid);

	@Query(nativeQuery = true)
	SubscriberMst getSubscriberDetails(int subid);

	@Query(value = "SELECT CASE WHEN COUNT(id) > 0 THEN 1 ELSE 0 END AS count FROM subscriber_mst WHERE mobile_no = :mobileno AND id !=:id", nativeQuery = true)
	Integer existsByMobileAndIdNot(String mobileno, int id);

	@Query(value = "select case when count(id)>0 then 1 else 0 end as count from subscriber_mst where casform_id=:casformid and id!=:id", nativeQuery = true)
	Integer existsByCasformIdAndIdNot(String casformid, int id);

	@Query(nativeQuery = true)
	SubscriberMst getSubscriberDetailsforInsertSmartcard(int subid);

	@Modifying
	@Transactional
	@Query(value = "update subscriber_mst set operator_id = :opid,area_id = :areaid,street_id = :streetid,updated_date=now() where id =:subid", nativeQuery = true)
	int updateubscribermstOperator(int opid, int areaid, int streetid, int subid);
	
	@Query(value="select * from subscriber_mst where is_delete=false and operator_id=:operatorid order by customer_name",nativeQuery = true)
	List<SubscriberMst> getSubscribermstByOperatorid(int operatorid);

	
	@Query(nativeQuery = true)
	List<RecurringSubscriberDTO>getRecurringSubscriberListByOperatorid(int operatorid);
	
	@Query(nativeQuery = true)
	List<RecurringSubscriberDTO>getRecurringSubscriberListByOperatoridAndSearchname(int operatorid,String searchname);
	
	@Query(nativeQuery = true)
	List<RecurringSubscriberDTO>getRecurringSubscriberListByOperatoridAndIsrecuring(int operatorid,boolean isrecuring);
	
	@Query(nativeQuery = true)
	List<RecurringSubscriberDTO>getRecurringSubscriberListByOperatoridSearchnameAndIsrecuring(int operatorid,String searchname,boolean isrecuring);
	
	@Query(value="select sm.area_id from subscriber_mst sm join subscriber_accounts sa on sm.id=sa.sub_id where sa.smartcard=:smartcard",nativeQuery = true)
	Integer getAreaidBySmartcard(String smartcard);
	
	@Modifying
	@Transactional
	@Query(value="update subscriber_mst set balance=(balance - :amount) where id =:subid",nativeQuery = true)
	Integer debitBalanceSubscriber(double amount,int subid);
	
	@Query(value="select*from subscriber_mst where operator_id=:operatorid limit 1",nativeQuery = true)
	SubscriberMst getbyOperatorid(int operatorid);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatorid(int operatorid);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaId(int operatorid,int areaid);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdAndStreetId(int operatorid,int areaid,int streetid);
	
	@Query(nativeQuery = true)
	List<AreaChangeDTO>getAreaChangeListByOperatorId(int operatorid);
	
	@Query(value = "select count(id) as count from subscriber_mst where email=:email and id!=:id", nativeQuery = true)
	int getCountByEmailAndId(String email,int id);
}
