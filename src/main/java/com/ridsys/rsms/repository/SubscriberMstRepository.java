package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.SubscriberDTO;
import com.ridsys.rsms.models.SubscriberMst;

import jakarta.transaction.Transactional;

@Repository
public interface SubscriberMstRepository extends JpaRepository<SubscriberMst, Integer> {
	int findAreaIdById(int id);

	double findLcoCommissionById(int id);

	@Query(value = "select count(id) as count from subscriber_mst where email=:email", nativeQuery = true)
	int getCountByEmail(String email);

	@Query(value = "select count(id) as count from subscriber_mst where mobile_no=:mobile", nativeQuery = true)
	int getCountByMobile(String mobile);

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
	
	@Query(value="select count(id) as count from subscriber_mst where mobile_no=:mobileno and id!=:id",nativeQuery = true)
	int getCountByMobileAndId(String mobileno,int id);
	
	@Query(value="select count(id) as count from subscriber_mst where casform_id=:casformid and id!=:id",nativeQuery = true)
	int getCountByCasformId(String casformid,int id);

}
