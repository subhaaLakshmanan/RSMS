package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.SmartcardAllocationDTO;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.smartcard_allocation;

import javax.transaction.Transactional;

@Repository
public interface SmartcardAllocationRepository extends JpaRepository<SmartcardAllocation, Integer> {
	@Query(nativeQuery = true)
	List<SmartcardAllocation> getallByisnotallocatedWithFCAS(String casname);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getallnotallocateddetails();

	@Query(value = "select*from smartcard_allocation where smartcard=:smartcard", nativeQuery = true)
	SmartcardAllocation getBySmartcard(String smartcard);

	@Query(value = "SELECT COUNT(sal.id) AS count FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE sal.is_allocated = FALSE AND sal.de_allocated = FALSE AND sal.is_defective = FALSE AND sal.operator_id = 0 AND cm.isactive = 1", nativeQuery = true)
	int getCountSmartcard();

//@Query(value="select*from smartcard_allocation where id=:id",nativeQuery = true)
//SmartcardAllocation getById(int id);
	@Query(nativeQuery = true)
	List<SmartcardAllocation> getAllocatedSmartcardlist();

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getAllSmartcardList();

	@Query(nativeQuery = true)
	SmartcardAllocation getbyId(int id);

	@Query(value = "select count(id) as count from smartcard_allocation where box_id=:boxid and id!=:id", nativeQuery = true)
	int getCountBox(String boxid, int id);

	@Query(value = "select count(id) as count from smartcard_allocation where box_id=:boxid", nativeQuery = true)
	int getBoxCount(String boxid);

	@Query(value = "select count(id) as count from smartcard_allocation where smartcard=:smartcard and id!=:id", nativeQuery = true)
	int getSmartcardCount(String smartcard, int id);

	@Query(value = "select count(id) as count from smartcard_allocation where smartcard=:smartcard", nativeQuery = true)
	int getSmartCount(String smartcard);

	@Query(value = "select castype from smartcard_allocation where smartcard=:smartcard", nativeQuery = true)
	int getCastype(String smartcard);

	@Query(value = "select*from smartcard_allocation where smartcard=:smartcard", nativeQuery = true)
	SmartcardAllocation getSmartcardAllocation(String smartcard);

	@Query(value = "select Max(id) as count from smartcard_allocation", nativeQuery = true)
	int getMaxCount();

	@Query(value = "select count(id) as count from smartcard_allocation where smartcard=:smartcard and box_id=:boxid and operator_id=:opid and is_allocated=true", nativeQuery = true)
	int getCountBySmartcardBoidOpid(String smartcard, String boxid, int opid);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set operator_id=:operatorid , updated_date = now(),is_emi=:isemi,total_amount=:totalamount,due_amount=:totalamount,is_allocated =:isallocated,de_allocated =:deallocated where smartcard =:smartcard", nativeQuery = true)
	int updateSmartcardAllocation(String smartcard, int operatorid, boolean isemi, double totalamount,
			boolean isallocated, boolean deallocated);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set operator_id=:lcoid, updated_date = now(),is_allocated =:isallocated,de_allocated = :deallocated where smartcard =:smartcard", nativeQuery = true)
	int updateoperator(String smartcard, int lcoid, boolean isallocated, boolean deallocated);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set operator_id=:lcoid, updated_date = now(),is_allocated =:isallocated,de_allocated = :deallocated where smartcard =:smartcard and box_id=:boxid", nativeQuery = true)
	int updateAllocation(String smartcard, String boxid, int lcoid, boolean isallocated, boolean deallocated);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getsearchdetailsReception(String searchname, int opid, int castype);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getsearchdetailsAll(String searchname, int opid);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getsearchdetailsAllReception(String searchname, int opid, int castype);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getsearchdetailsAlls(String searchname, int opid);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getDeAllocatedSmartcardlistReception(int castype);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getDeAllocatedSmartcardlistAll();

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getReallocationsmartcardlist();

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getOperatorwiseSublist(int opid);

	@Modifying
	@Transactional
	@Query(value = "delete from smartcard_allocation where smartcard=:smartcard and box_id=:boxid", nativeQuery = true)
	int deleteDeallocatedSmartcard(String smartcard, String boxid);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set updated_date = now(),de_allocated = true,is_allocated= false,operator_id=0 where smartcard = :smartcard and box_id = :boxid", nativeQuery = true)
	int updateDeallocationSmartcard(String smartcard, String boxid);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set updated_date = now(),is_defective = :isdefective,is_allocated =:isallocated,de_allocated=:deallocated where smartcard =:smartcard and box_id = :boxid", nativeQuery = true)
	int updatedefectivesmartcard(String smartcard, String boxid, boolean isdefective, boolean isallocated,
			boolean deallocated);

	@Modifying
	@Transactional
	@Query(value = " update smartcard_allocation set updated_date = now(),is_allocated = true,allocation_date = now(),sub_id = :subid ,operator_id=:opid where smartcard =:smartcard", nativeQuery = true)
	int updateisAllocation(String smartcard, int opid, int subid);

	@Query(value = "select count(*) as count from smartcard_allocation where smartcard=:smartcard and box_id=:boxid and operator_id=:opid and is_allocated=true", nativeQuery = true)
	int getcountbysmartcard_boxid_operatorid_isallocated(String smartcard, String boxid, int opid);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set updated_date = now(),is_allocated = :isallocated,allocation_date = now(),sub_id = :subid,is_defective=:isdefective where smartcard =:smartcard  and box_id=:boxid", nativeQuery = true)
	int updateIsAllocation(String smartcard, String boxid, int subid, boolean isallocated, boolean isdefective);

	@Query(value = "select count(id) as count from smartcard_allocation where (operator_id is null or operator_id=0) and smartcard=:smartcard", nativeQuery = true)
	int getCountBySmartcard(String smartcard);

	@Query(value = "select count(id) as id from smartcard_allocation where (sub_id is null or sub_id=0) and operator_id=:opid and smartcard=:smartcard", nativeQuery = true)
	Long checkisallocatedtosub(String smartcard, int opid);

	SmartcardAllocation findSmartcardAllocationBySmartcard(String smartcard);

	@Query("SELECT  coalesce(sum(totalamount/360),0) as totalamount from smartcard_allocation  where smartcard=:smartcard")
	double getPerDayEMIAmt(String smartcard);

	Optional<SmartcardAllocation> findBySmartcard(String smartcard);

	Optional<SmartcardAllocation> findByBoxid(String box);

	@Query("SELECT s.castype FROM smartcard_allocation s WHERE s.smartcard = :smartcard")
	Integer findCastypeBySmartcard(String smartcard);
	
	@Query(value="select op.operator_name as operatorname from smartcard_allocation sa,operator op where op.operator_id=sa.operator_id and sa.smartcard=:smartcard", nativeQuery = true)
	String getOperatorName(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set due_amount=:newDueAmount,updated_date = now()  where smartcard=:smartcard", nativeQuery = true)
	void UpdateEmi(String smartcard, double newDueAmount);

	
	@Query(nativeQuery = true)
	List<SmartcardAllocationDTO>getAllSmartcardByOperatorCasTypeIsNotAllocated(int operatorid,int castype);
	
	@Query(value="select count(id) as count from smartcard_allocation where smartcard=:smartcard and (sub_id is null or sub_id = 0)",nativeQuery = true)
	int checkCountBySmartcard(String smartcard);
	
	@Modifying
	@Transactional
	@Query(value="update smartcard_allocation set updated_date = now(),is_allocated =:isallocated,sub_id =:subid ,operator_id=:opid where smartcard =:smartcard",nativeQuery = true)
	int updateSmartcardallocationSubidOpId(int subid,int opid,boolean isallocated,String smartcard);
	
	@Modifying
	@Transactional
	@Query(value="update smartcard_allocation set updated_date = now(),is_allocated =:isallocated,sub_id =:subid ,operator_id=:opid where operator_id =:oldopid",nativeQuery = true)
	int updateSubidOpId(int subid,int opid,boolean isallocated,int oldopid);
	
	@Query(value="select is_emi as emi from smartcard_allocation where smartcard=:smartcard",nativeQuery = true)
	boolean checkEmibySmartcard(String smartcard);
	
	@Modifying
	@Transactional
	@Query(value="update smartcard_allocation set is_emi=:isemi,updated_date = now() where smartcard =:smartcard",nativeQuery = true)
	int UpdateEmiStatus(String smartcard,boolean isemi);
	
	@Modifying
	@Transactional
	@Query(value="update smartcard_allocation set box_id=:newboxid,updated_date = now() where smartcard=:smartcard and  box_id=:oldboxid",nativeQuery = true)
	int ReplaceBoxId(String newboxid,String smartcard,String oldboxid);
	
	@Query(value = "select*from smartcard_allocation where box_id=:boxid", nativeQuery = true)
	SmartcardAllocation getByBoxid(String boxid);
	
	@Modifying
	@Transactional
	@Query(value="update smartcard_allocation set smartcard=NULL,updated_date = now() where smartcard=:smartcard and  box_id=:boxid",nativeQuery = true)
	Integer UpdateUnpairSmartcardAllocation(String smartcard,String boxid);
	
	@Modifying
	@Transactional
	@Query(value="update smartcard_allocation set box_id=NULL,updated_date = now() where smartcard=:smartcard and  box_id=:boxid",nativeQuery = true)
	Integer UpdateUnpairBoxidAllocation(String smartcard,String boxid);
	
	@Modifying
	@Transactional
	@Query(value="delete from smartcard_allocation where smartcard=:smartcard",nativeQuery = true)
	Integer DeletesmartcardInSmartcardAllocation(String smartcard);
	
	@Modifying
	@Transactional
	@Query(value="update smartcard_allocation set smartcard=:smartcard,updated_date = now() where box_id=:boxid",nativeQuery = true)
	Integer UpdateReplaceSmartcard(String smartcard,String boxid);
	
	
	@Modifying
	@Transactional
	@Query(value="update smartcard_allocation set box_id=:boxid,updated_date = now() where smartcard=:smartcard",nativeQuery = true)
	Integer UpdateReplaceBoxid(String smartcard,String boxid);
	
	@Query(value="select coalesce(due_amount,0) as due_amount from smartcard_allocation where smartcard =:smartcard",nativeQuery=true)
	Double getDueAmount(String smartcard);
	
	@Query(value="SELECT COUNT(sal.smartcard) AS count FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE sal.operator_id = 0 AND sal.is_allocated = 0",nativeQuery = true)
	Integer getTotalMsoCountByReception();
	
	@Query(value="SELECT COUNT(sal.smartcard) AS count FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE cm.isactive = 1 AND sal.operator_id = 0 AND sal.is_allocated = 0",nativeQuery = true)
	Integer getTotalMsoCountByAll();
	
	@Query(value="select count(sal.smartcard)  as count from smartcard_allocation sal join cas_master cm on cm.id=sal.castype where sal.operator_id!=0 and (sal.sub_id=0 or sal.sub_id is null)",nativeQuery = true)
	Integer getTotalLcoCountByReception();
	
	@Query(value="select count(sal.smartcard)  as count from smartcard_allocation sal join cas_master cm on cm.id=sal.castype where cm.isactive=1 and sal.operator_id!=0 and (sal.sub_id=0 or sal.sub_id is null)",nativeQuery = true)
	Integer getTotalLcoCountByAll();
	
	@Query(value="select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.status=0",nativeQuery = true)
	Integer getTotalNewCountByReception();
	
	@Query(value="select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.status=0 and cm.isactive=1",nativeQuery = true)
	Integer getTotalNewCountByAll();
	
	
	@Query(value="SELECT COUNT(id) AS count FROM smartcard_package WHERE expiry_date >= NOW()  AND smartcard IN (SELECT sa.smartcard  FROM smartcard_allocation sal JOIN subscriber_accounts sa ON sal.smartcard = sa.smartcard  JOIN cas_master cm ON sal.castype = cm.id WHERE sa.status = 1)",nativeQuery = true)
	Integer getTotalCountBySubscribtionNotExpiryReception();
	
	@Query(value="SELECT COUNT(sph1.smartcard) as count FROM subscriber_package_history sph1 JOIN (SELECT MAX(id) as max_id FROM subscriber_package_history GROUP BY smartcard) sph2 ON sph1.id = sph2.max_id JOIN subscriber_accounts sa ON sa.smartcard = sph1.smartcard AND sa.status = 1 and sa.isblock_box=0 WHERE sph1.expiry_date >= NOW()",nativeQuery = true)
	Integer getTotalCountBySubscriptionNotExpiryAll();
	
	@Query(value="select count(smartcard) as count from smartcard_package where expiry_date<now() and smartcard in (SELECT sa.smartcard  FROM smartcard_allocation sal JOIN subscriber_accounts sa ON sal.smartcard = sa.smartcard  JOIN cas_master cm ON sal.castype = cm.id WHERE sa.status = 1)",nativeQuery = true)
	Integer getTotalCountBySubscribtionExpiryReception();
	
	@Query(value="SELECT COUNT(sph1.smartcard) as count FROM subscriber_package_history sph1 JOIN (SELECT MAX(id) as max_id FROM subscriber_package_history GROUP BY smartcard) sph2 ON sph1.id = sph2.max_id JOIN subscriber_accounts sa ON sa.smartcard = sph1.smartcard  WHERE sph1.expiry_date < NOW()  and sa.isblock_box=0 and sa.status=1",nativeQuery = true)
	Integer getTotalCountBySubscribtionExpiryAll();
	
	@Query(value="select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.isblock_box=true",nativeQuery = true)
	Integer getTotalBlockCountReception();
	
	@Query(value="select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.isblock_box=true and cm.isactive=1",nativeQuery = true)
	Integer getTotalBlockCountAll();
	
	@Query(value="select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join smartcard_package sp on sp.smartcard=sa.smartcard where sa.status=1 and sa.isblock_box=false",nativeQuery = true)
	Integer getTotalActiveCountReception();
	
	@Query(value="select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join smartcard_package sp on sp.smartcard=sa.smartcard where sa.status=1 and sa.isblock_box=false and sal.castype!=8",nativeQuery = true)
	Integer getTotalActiveCountAll();
	
	
	@Query(value="select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join smartcard_package sp on sp.smartcard=sa.smartcard where sa.status=2 and sa.isblock_box=false",nativeQuery = true)
	Integer getTotalDeactiveCountReception();
	
	@Query(value="select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join smartcard_package sp on sp.smartcard=sa.smartcard where sa.status=2 and sa.isblock_box=false and sal.castype!=8",nativeQuery = true)
	Integer getTotalDeactiveCountAll();
	
	@Query(value = "select operator_id from smartcard_allocation where smartcard=:smartcard",nativeQuery = true)
	Integer getOperatorIdBySmartcard(String smartcard);
	
}
