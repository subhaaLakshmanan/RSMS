package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.SmartcardAllocationDTO;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.smartcard_allocation;

import javax.persistence.NamedNativeQuery;
import javax.transaction.Transactional;

@Repository
public interface SmartcardAllocationRepository extends JpaRepository<SmartcardAllocation, Integer> {
//	@Query(nativeQuery = true)
//	List<SmartcardAllocation> getallByisnotallocatedWithFCAS(String casname);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getallByisnotallocatedReception();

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

	@Query(value = "select COALESCE(MAX(id), 0)  as count from smartcard_allocation", nativeQuery = true)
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
	@Query(value = "update smartcard_allocation set operator_id=:lcoid, updated_date = now(),is_allocated =:isallocated,de_allocated = :deallocated,is_emi=:isemi,total_amount=:totalamount,due_amount=:totalamount where smartcard =:smartcard", nativeQuery = true)
	int updateoperator(String smartcard, int lcoid, boolean isallocated, boolean deallocated, boolean isemi,
			double totalamount);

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
	@Query(value = "update smartcard_allocation set updated_date = now(),de_allocated = true,is_allocated= false,operator_id=0,is_emi=0,due_amount=0.000,total_amount=0.000 where smartcard = :smartcard and box_id = :boxid", nativeQuery = true)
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

	@Query(value = "select op.operator_name as operatorname from smartcard_allocation sa,operator op where op.operator_id=sa.operator_id and sa.smartcard=:smartcard", nativeQuery = true)
	String getOperatorName(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set due_amount=:newDueAmount,updated_date = now()  where smartcard=:smartcard", nativeQuery = true)
	void UpdateEmi(String smartcard, double newDueAmount);

	@Query(nativeQuery = true)
	List<SmartcardAllocationDTO> getAllSmartcardByOperatorCasTypeIsNotAllocated(int operatorid, int castype);

	@Query(nativeQuery = true)
	List<SmartcardAllocationDTO> getAllSmartcardByOperatorCasTypeIsNotAllocated1(int operatorid, String castype);
	
	@Query(nativeQuery = true)
	List<SmartcardAllocationDTO>getAllBoxidByOperatorCasTypeIsNotAllocated(int operatorid,String castype);

	@Query(value = "select count(id) as count from smartcard_allocation where smartcard=:smartcard and (sub_id is null or sub_id = 0)", nativeQuery = true)
	int checkCountBySmartcard(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set updated_date = now(),is_allocated =:isallocated,sub_id =:subid ,operator_id=:opid where smartcard =:smartcard", nativeQuery = true)
	int updateSmartcardallocationSubidOpId(int subid, int opid, boolean isallocated, String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set updated_date = now(),is_allocated =:isallocated,sub_id =:subid ,operator_id=:opid where operator_id =:oldopid", nativeQuery = true)
	int updateSubidOpId(int subid, int opid, boolean isallocated, int oldopid);

	@Query(value = "select is_emi as emi from smartcard_allocation where smartcard=:smartcard", nativeQuery = true)
	boolean checkEmibySmartcard(String smartcard);

	@Query(value = "select is_emi as emi from smartcard_allocation where smartcard=:smartcard", nativeQuery = true)
	Byte checkEmibySmartcard1(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set is_emi=:isemi,updated_date = now() where smartcard =:smartcard", nativeQuery = true)
	int UpdateEmiStatus(String smartcard, boolean isemi);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set box_id=:newboxid,updated_date = now() where smartcard=:smartcard and  box_id=:oldboxid", nativeQuery = true)
	int ReplaceBoxId(String newboxid, String smartcard, String oldboxid);

	@Query(value = "select*from smartcard_allocation where box_id=:boxid", nativeQuery = true)
	SmartcardAllocation getByBoxid(String boxid);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set smartcard=NULL,updated_date = now() where smartcard=:smartcard and  box_id=:boxid", nativeQuery = true)
	Integer UpdateUnpairSmartcardAllocation(String smartcard, String boxid);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set box_id=NULL,updated_date = now() where smartcard=:smartcard and  box_id=:boxid", nativeQuery = true)
	Integer UpdateUnpairBoxidAllocation(String smartcard, String boxid);

	@Modifying
	@Transactional
	@Query(value = "delete from smartcard_allocation where smartcard=:smartcard", nativeQuery = true)
	Integer DeletesmartcardInSmartcardAllocation(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set smartcard=:smartcard,updated_date = now() where box_id=:boxid", nativeQuery = true)
	Integer UpdateReplaceSmartcard(String smartcard, String boxid);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set box_id=:boxid,updated_date = now() where smartcard=:smartcard", nativeQuery = true)
	Integer UpdateReplaceBoxid(String smartcard, String boxid);

	@Query(value = "select coalesce(due_amount,0) as due_amount from smartcard_allocation where smartcard =:smartcard", nativeQuery = true)
	Double getDueAmount(String smartcard);

	@Query(value = "SELECT COUNT(sal.smartcard) AS count FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE sal.operator_id = 0 AND sal.is_allocated = 0", nativeQuery = true)
	Integer getTotalMsoCountByReception();

	@Query(value = "SELECT COUNT(sal.smartcard) AS count FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE cm.isactive = 1 AND sal.operator_id = 0 AND sal.is_allocated = 0", nativeQuery = true)
	Integer getTotalMsoCountByAll();

	@Query(value = "select count(sal.smartcard)  as count from smartcard_allocation sal join cas_master cm on cm.id=sal.castype where sal.operator_id!=0 and (sal.sub_id=0 or sal.sub_id is null)", nativeQuery = true)
	Integer getTotalLcoCountByReception();

	@Query(value = "select count(sal.smartcard)  as count from smartcard_allocation sal join cas_master cm on cm.id=sal.castype where cm.isactive=1 and sal.operator_id!=0 and (sal.sub_id=0 or sal.sub_id is null)", nativeQuery = true)
	Integer getTotalLcoCountByAll();

	@Query(value = "select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.status=0", nativeQuery = true)
	Integer getTotalNewCountByReception();

	@Query(value = "select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.status=0 and cm.isactive=1", nativeQuery = true)
	Integer getTotalNewCountByAll();

	@Query(value = "SELECT COUNT(id) AS count FROM smartcard_package WHERE expiry_date >= NOW()  AND smartcard IN (SELECT sa.smartcard  FROM smartcard_allocation sal JOIN subscriber_accounts sa ON sal.smartcard = sa.smartcard  JOIN cas_master cm ON sal.castype = cm.id WHERE sa.status = 1)", nativeQuery = true)
	Integer getTotalCountBySubscribtionNotExpiryReception();

	@Query(value = "SELECT COUNT(sph1.smartcard) as count FROM subscriber_package_history sph1 JOIN (SELECT MAX(id) as max_id FROM subscriber_package_history GROUP BY smartcard) sph2 ON sph1.id = sph2.max_id JOIN subscriber_accounts sa ON sa.smartcard = sph1.smartcard AND sa.status = 1 and sa.isblock_box=0 WHERE sph1.expiry_date >= NOW()", nativeQuery = true)
	Integer getTotalCountBySubscriptionNotExpiryAll();

	@Query(value = "select count(smartcard) as count from smartcard_package where expiry_date<now() and smartcard in (SELECT sa.smartcard  FROM smartcard_allocation sal JOIN subscriber_accounts sa ON sal.smartcard = sa.smartcard  JOIN cas_master cm ON sal.castype = cm.id WHERE sa.status = 1)", nativeQuery = true)
	Integer getTotalCountBySubscribtionExpiryReception();

	@Query(value = "SELECT COUNT(sph1.smartcard) as count FROM subscriber_package_history sph1 JOIN (SELECT MAX(id) as max_id FROM subscriber_package_history GROUP BY smartcard) sph2 ON sph1.id = sph2.max_id JOIN subscriber_accounts sa ON sa.smartcard = sph1.smartcard  WHERE sph1.expiry_date < NOW()  and sa.isblock_box=0 and sa.status=1", nativeQuery = true)
	Integer getTotalCountBySubscribtionExpiryAll();

	@Query(value = "select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.isblock_box=true", nativeQuery = true)
	Integer getTotalBlockCountReception();

	@Query(value = "select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.isblock_box=true and cm.isactive=1", nativeQuery = true)
	Integer getTotalBlockCountAll();

	@Query(value = "select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join smartcard_package sp on sp.smartcard=sa.smartcard where sa.status=1 and sa.isblock_box=false", nativeQuery = true)
	Integer getTotalActiveCountReception();

	@Query(value = "select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join smartcard_package sp on sp.smartcard=sa.smartcard where sa.status=1 and sa.isblock_box=false and sal.castype!=8", nativeQuery = true)
	Integer getTotalActiveCountAll();

	@Query(value = "select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join smartcard_package sp on sp.smartcard=sa.smartcard where sa.status=2 and sa.isblock_box=false", nativeQuery = true)
	Integer getTotalDeactiveCountReception();

	@Query(value = "select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join smartcard_package sp on sp.smartcard=sa.smartcard where sa.status=2 and sa.isblock_box=false and sal.castype!=8", nativeQuery = true)
	Integer getTotalDeactiveCountAll();

	@Query(value = "select operator_id from smartcard_allocation where smartcard=:smartcard", nativeQuery = true)
	Integer getOperatorIdBySmartcard(String smartcard);

	@Query(value = "select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where  sa.status=0 and sal.operator_id=:operatorid", nativeQuery = true)
	Integer getTotalNewCountReceptionByOperatorid(int operatorid);

	@Query(value = "select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where  sa.status=0 and sal.operator_id=:operatorid and cm.isactive=1", nativeQuery = true)
	Integer getTotalNewCountAllByOperatorid(int operatorid);

	@Query(value = "select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.isblock_box=false and sa.status=1 and sal.operator_id=:operatorid", nativeQuery = true)
	Integer getTotalActiveCountReceptionByOpid(int operatorid);

	@Query(value = "select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where  sa.isblock_box=false and sa.status=1 and cm.isactive=1 and sal.operator_id=:operatorid", nativeQuery = true)
	Integer getTotalActiveCountAllByOpid(int operatorid);

	@Query(value = "select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts as sa on sa.smartcard=sal.smartcard join smartcard_package sp  on sp.smartcard=sa.smartcard join cas_master cm on cm.id=sal.castype where  sa.isblock_box=false and sa.status=2 and sal.operator_id=:operatorid", nativeQuery = true)
	Integer getTotalDeactiveCountReceptionByOpid(int operatorid);

	@Query(value = "select count(sa.id) as count from smartcard_allocation sal join subscriber_accounts as sa on sa.smartcard=sal.smartcard join smartcard_package sp  on sp.smartcard=sa.smartcard join cas_master cm on cm.id=sal.castype where  sa.isblock_box=false and sa.status=2 and sal.operator_id=:operatorid and cm.isactive=1", nativeQuery = true)
	Integer getTotalDeactiveCountAllByOpid(int operatorid);

	@Query(value = "select count(sph.smartcard) as count from smartcard_package sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join subscriber_mst  sm on sm.id=sa.sub_id where  sph.created_date<=:date and sph.expiry_date>=:date and sa.isblock_box=0", nativeQuery = true)
	Integer getNotExpiryReceptionCountByDate(String date);

	@Query(value = "select count(sph.smartcard) as count from smartcard_package sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join subscriber_mst  sm on sm.id=sa.sub_id where  sph.created_date<=:date and sph.expiry_date>=:date and sa.isblock_box=0 and sm.operator_id=:operatorid", nativeQuery = true)
	Integer getNotExpiryReceptionCountByDateOpid(String date, int operatorid);

	@Query(value = "SELECT COUNT(sph1.smartcard) as count FROM subscriber_package_history sph1 JOIN (SELECT MAX(id) as max_id FROM subscriber_package_history where created_date<=:date GROUP BY smartcard) sph2 ON sph1.id = sph2.max_id JOIN subscriber_accounts sa ON sa.smartcard = sph1.smartcard WHERE sph1.created_date<=:date and sph1.expiry_date>=:date and sa.isblock_box=0", nativeQuery = true)
	Integer getNotExpiryAllCountByDate(String date);

	@Query(value = "SELECT COUNT(sph1.smartcard) as count FROM subscriber_package_history sph1 JOIN (SELECT MAX(id) as max_id FROM subscriber_package_history where created_date<=:date GROUP BY smartcard) sph2 ON sph1.id = sph2.max_id JOIN subscriber_accounts sa ON sa.smartcard = sph1.smartcard JOIN subscriber_mst sm ON sm.id=sa.sub_id  WHERE sph1.created_date<=:date and sph1.expiry_date>=:date and sa.isblock_box=0  and sm.operator_id=:operatorid", nativeQuery = true)
	Integer getNotExpiryAllCountByDateOpid(String date, int operatorid);

	@Query(value = "select count(sph.smartcard) as count from smartcard_package sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join subscriber_mst  sm on sm.id=sa.sub_id where  sph.created_date<:date and sph.expiry_date<:date and sa.isblock_box=0", nativeQuery = true)
	Integer getExpiryReceptionCountByDate(String date);

	@Query(value = "select count(sph.smartcard) as count from smartcard_package sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join subscriber_mst  sm on sm.id=sa.sub_id where  sph.created_date<:date and sph.expiry_date<:date and sa.isblock_box=0 and sm.operator_id=:operatorid", nativeQuery = true)
	Integer getExpiryReceptionCountByDateOpid(String date, int operatorid);

	@Query(value = "SELECT COUNT(sph1.smartcard) as count FROM subscriber_package_history sph1 JOIN (SELECT MAX(id) as max_id FROM subscriber_package_history where created_date<=:date GROUP BY smartcard) sph2 ON sph1.id = sph2.max_id JOIN subscriber_accounts sa ON sa.smartcard = sph1.smartcard WHERE sph1.created_date<:date and sph1.expiry_date<:date and sa.isblock_box=0", nativeQuery = true)
	Integer getExpiryAllCountByDate(String date);

	@Query(value = "SELECT COUNT(sph1.smartcard) as count FROM subscriber_package_history sph1 JOIN (SELECT MAX(id) as max_id FROM subscriber_package_history where created_date<=:date GROUP BY smartcard) sph2 ON sph1.id = sph2.max_id JOIN subscriber_accounts sa ON sa.smartcard = sph1.smartcard JOIN subscriber_mst sm ON sm.id=sa.sub_id  WHERE sph1.created_date<:date and sph1.expiry_date<:date and sa.isblock_box=0  and sm.operator_id=:operatorid", nativeQuery = true)
	Integer getExpiryAllCountByDateOpid(String date, int operatorid);

	@Query(value = "select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.isblock_box=true and sal.operator_id=:operatorid", nativeQuery = true)
	Integer getTotalBlockCountReceptionByOpid(int operatorid);

	@Query(value = "select count(sa.smartcard) count from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype where sa.isblock_box=true and sal.operator_id=:operatorid and cm.isactive=1", nativeQuery = true)
	Integer getTotalBlockCountAllByOpid(int operatorid);

	@Query(nativeQuery = true)
	List<SmartcardAllocationDTO> getNetworkActivecount(String date);

	@Query(nativeQuery = true)
	List<SmartcardAllocationDTO> getNetworkDectivecount(String date);

	@Query(value = "select smartcard from smartcard_allocation where castype=:castype and (sub_id=0 or sub_id is null) and (operator_id=0 or operator_id is null) and is_allocated=false and isactive=1", nativeQuery = true)
	List<String> getAllocationSmartcardByCastype(int castype);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getAllocatedListAllByOpid(int opid);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getAllocatedListAllBySearchname(String searchname);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getAllocatedListReceptionByOpid(int opid);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getAllocatedListReceptionBySearchname(String searchname);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getDeallocatedListReception(int castype);

	@Query(nativeQuery = true, value = "SELECT sa.id AS id, IF(sa.smartcard IS NULL, 0, sa.smartcard) AS smartcard,sa.box_id AS boxid,  o.Operator_Name AS operatorname,if(sa.cottonbox='0','No cotton box',sa.cottonbox) as cottonbox ,cm.cas_name as casname,if(sa.is_allocated,'Allocated','Not Allocated') as allocationstatus,if(sa.is_defective,'Yes','No') as defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,if(sa.de_allocated,'Yes','No') as deallocateddisplay,sa.isdelete FROM smartcard_allocation AS sa JOIN operator AS o ON sa.operator_id = o.Operator_ID JOIN cas_master cm ON cm.id = sa.castype LEFT JOIN subscriber_accounts sa2 ON sa.smartcard = sa2.smartcard WHERE  sa.is_defective = false AND cm.isactive = 1 AND sa.isdelete = false AND sa.de_allocated = true AND sa2.smartcard IS NULL")
	List<Map<String, Object>> getDeallocatedListAll();

	@Query(value = "select count(sa.id) as count from  smartcard_allocation as sa  where date(sa.created_date) between '2024-03-13' and '2024-03-14' and SUBSTRING(box_id,5,3) = '880' and operator_id =0", nativeQuery = true)
	int getCountMsoEndBatch();

	@Query(value = "select count(sa.id) as count from  smartcard_allocation as sa  where operator_id =0", nativeQuery = true)
	int getCountMsoEndAll();
//	@NamedNativeQuery(name = "SmartcardAllocation.getDeallocatedListAll", query = "", resultSetMapping = "Mapping.DeallocateDetails")

	@Query(value = "select smartcard from smartcard_allocation where  box_id=:boxid", nativeQuery = true)
	String getSmartcardByBoxid(String boxid);

	@Query(value = "select count(id) as count from smartcard_allocation where smartcard=:smartcard and (cottonbox=0 or cottonbox is null)", nativeQuery = true)
	Integer getCountByCottonBox(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set cottonbox=:cottonbox  where smartcard =:smartcard", nativeQuery = true)
	Integer updateCottonbox(String smartcard, String cottonbox);

//	@Query(value = "select cottonbox from smartcard_allocation  where SUBSTRING(box_id,5,3) = :model  and cottonbox!=0 and operator_id =:operatorid group by cottonbox ORDER BY cottonbox ASC", nativeQuery = true)
	@Query(value="SELECT cottonbox FROM smartcard_allocation WHERE SUBSTRING(box_id,5,3)  =:model  AND operator_id =:operatorid AND cottonbox <> '0'  AND cottonbox <> '' GROUP BY cottonbox ORDER BY cottonbox ASC",nativeQuery = true)
	List<String> getCottonbox(String model,int operatorid);
	
	
	@Query(value="select cottonbox from smartcard_allocation  where  cottonbox!=0 and operator_id =:operatorid group by cottonbox ORDER BY cottonbox ASC",nativeQuery = true)
	List<String> getCottonbox(int operatorid);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getCartonBoxDetails(String model, String cottonbox);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getCartonBoxDetailsByModel(String model,int operatorid);
	
	@Query(nativeQuery = true)
	List<SmartcardAllocation> getOpCartonBoxDetails(String model, String cottonbox, int operatorid);
	
	@Query(nativeQuery = true)
	List<SmartcardAllocation> getOperatorCartonBoxDetails(List<Integer> operatorid);
	
	@Query(nativeQuery = true)
	List<SmartcardAllocation> getCartonboxList();

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getSearchSmartcard(String searchname);

	@Query(value = "select smartcard from smartcard_allocation where is_allocated=false and find_in_set(castype,:castype) and operator_id=0 union all select smartcard from smartcard_allocation where is_defective=1", nativeQuery = true)
	List<String> getAllSmartcardByCastypeIsNotAllocated(String castype);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set operator_id=:operatorid,is_allocated=0 where smartcard=:smartcard", nativeQuery = true)
	Integer UpdateSmartcardIsNotallocated(int operatorid, String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set operator_id=:operatorid where smartcard=:smartcard", nativeQuery = true)
	Integer UpdateSmartcardIsAllocated(int operatorid, String smartcard);

	@Query(nativeQuery = true)
	List<SmartcardAllocation> getSmartcardList();

	@Query(value = "select count(id) as count from smartcard_allocation where smartcard=:smartcard and box_id=:boxid and is_allocated=false", nativeQuery = true)
	int getCountBySmartcardBoxoidOpid(String smartcard, String boxid);

	@Query(value = "select count(id) as count from smartcard_allocation where smartcard=:smartcard and issuspend=1", nativeQuery = true)
	Integer getBySmartcardIssuspend(String smartcard);

	@Query(value = "select coalesce(count(smartcard),0) as count from smartcard_allocation where (sub_id is null or sub_id=0) and operator_id=:operatorid", nativeQuery = true)
	Integer getNotAllocatedCountByOpid(int operatorid);

	@Query(value = "select smartcard,box_id as boxid,if(is_allocated,'Allocated','Not Allocated') as status from smartcard_allocation where sub_id is null and operator_id=:operatorid", nativeQuery = true)
	List<Map<String, Object>> getNotAllocatedListByOpid(int operatorid);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set smartcard =:newsmartcard,updated_date = now() where smartcard=:oldsmartcard", nativeQuery = true)
	int replace_smartcard(String newsmartcard, String oldsmartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_allocation set box_id =:newboxid,updated_date = now() where box_id=:oldboxid", nativeQuery = true)
	int replace_boxid(String newboxid, String oldboxid);

	@Query(value = "select count(sal.smartcard) as count from smartcard_allocation sal,subscriber_accounts sa,subscriber_mst sm,cas_master cm where sa.castype=cm.id and sm.is_delete=false and sm.area_id in :areaid and sm.id=sa.sub_id and sa.smartcard=sal.smartcard and sal.operator_id=:operatorid", nativeQuery = true)
	Integer getSublcoTotalConnectionCount(List<Integer> areaid, int operatorid);
	
	@Query(value = "select count(sal.id) count from smartcard_allocation sal,subscriber_accounts sa,subscriber_mst sm,cas_master cm where sa.castype=cm.id and sm.id=sa.sub_id and sa.status=0 and sal.smartcard=sa.smartcard and sm.area_id in :areaid and sal.operator_id=:operatorid", nativeQuery = true)
	Integer getSublcoNewSmartcard(List<Integer> areaid, int operatorid);

	@Query(value = "select count(sa.smartcard) as count from subscriber_accounts as sa,subscriber_mst as sm,cas_master cm where sa.castype=cm.id and sm.operator_id=:operatorid and sm.area_id in :areaid and sm.id=sa.sub_id  and sa.isblock_box= false and status=:status", nativeQuery = true)
	Integer getSublcoActiveOrDeactiveCount(List<Integer> areaid, int operatorid, int status);

	@Query(value = "select count(id) as count from subscriber_mst where operator_id=:operatorid and area_id in :areaid and id  not in (select sub_id from subscriber_accounts)", nativeQuery = true)
	Integer getSublcoNewCount(List<Integer> areaid, int operatorid);
	
	@Query(value="select coalesce(chip_id,'-') as chip_id from smartcard_allocation where smartcard=:smartcard",nativeQuery = true)
	String getChipid(String smartcard);
	
	@Query(value="select  concat(smartcard,'-',box_id) as smartcard  from smartcard_allocation where smartcard like :searchname or box_id like :searchname or chip_id like :searchname and model like :searchname limit 25",nativeQuery = true)
	List<String> getSmartcardBoxList(String searchname);
	
	@Query(value="select sal.smartcard,sal.box_id as boxid,sal.chip_id as chipid,sal.model,op.operator_name as operatorname,op.operator_id as operatorid,op.Contact_Number1 as mobileno from operator op,smartcard_allocation sal where op.operator_id=sal.operator_id and sal.smartcard=:smartcard",nativeQuery = true)
	Map<String, Object>getSearchDetails(String smartcard);
	
	
	@Query(value="select count(id) as count from smartcard_allocation where smartcard !=:smartcard and chip_id=:chipid",nativeQuery = true)
	Integer checkChipid(String smartcard,String chipid);
	
	@Query(value="SELECT sm.id, sm.model_no as modelno FROM stb_model sm left join (select model_no from stb_model where model_no in :modellist) as excluded on excluded.model_no=sm.model_no JOIN smartcard_allocation sl ON sl.model =  sm.model_no AND sl.model IS NOT NULL  AND sl.model != 0  AND sl.operator_id = :operatorid WHERE excluded.model_no IS NULL group by sm.id",nativeQuery = true)
	List<Map<String, Object>> getAvailableModelListByOpid(int operatorid,List<Integer> modellist);
	
	@Query(value="select id,model_no as modelno from stb_model where id in :modellist",nativeQuery = true)
	List<Map<String, Object>>getAllocatedModelListByOpid(List<Integer> modellist);
	
	@Query(value="select operator_id from smartcard_allocation where smartcard=:smartcard",nativeQuery = true)
	Integer getOpid(String smartcard);
	
	@Query(value="select ca.id,ca.cas_name,if(ca.isactive,'Active','Deactive') as status,st.count from cas_master ca join(select sa.castype,count(sa.smartcard) as count from smartcard_allocation sa  group by sa.castype) st on st.castype=ca.id where ca.isactive=1",nativeQuery = true)
	List<Map<String, Object>> getAllCaswiseBoxDetails();
	
//	@Query(value="select ca.id,ca.cas_name,if(ca.isactive,'Active','Deactive') as status,st.count from cas_master ca join(select sa.castype,count(sa.smartcard) as count from smartcard_allocation sa  group by sa.castype) st on st.castype=ca.id",nativeQuery = true)
	@Query(value="SELECT CASE WHEN ca.id IN (1,8) THEN 'RCAS' ELSE ca.cas_name END AS cas_name, IF(SUM(ca.isactive) > 0, 'Active', 'Deactive') AS status,SUM(st.count) AS count FROM cas_master ca JOIN (SELECT sa.castype, COUNT(sa.smartcard) AS count  FROM smartcard_allocation sa GROUP BY sa.castype) st ON st.castype = ca.id GROUP BY CASE WHEN ca.id IN (1,8) THEN 'RCAS' ELSE ca.cas_name END",nativeQuery = true)
	List<Map<String, Object>>getReceptionCaswiseBoxDetails();

	@Query(value="select count(*) from smartcard_allocation sl join cas_master cm where cm.id=sl.castype",nativeQuery = true)
	Integer getReceptionTotalSmartCount();
	
//	@Query(value="select count(*) from smartcard_allocation sl join cas_master cm where cm.id=sl.castype and cm.isactive=true",nativeQuery = true)
	@Query(value="select count(*) from smartcard_allocation sl  join cas_master cm where cm.id=sl.castype and cm.isactive=true and smartcard in(select smartcard from subscriber_package_history group by smartcard)",nativeQuery = true)
	Integer getAllTotalSmartCount();
	
	@Query(value = "select count(id) as id from smartcard_allocation where  operator_id=:opid and smartcard=:smartcard", nativeQuery = true)
	Integer checkSmartUnderOpid(String smartcard, int opid);
	
	@Query(value = "select box_id from smartcard_allocation where  smartcard=:smartcard", nativeQuery = true)
	String getBoxidBySmartcard(String smartcard);

	@Query(value="select coalesce(SUBSTRING(box_id,5,3),0) as model from smartcard_allocation where smartcard=:smartcard",nativeQuery = true)
	Integer getModelBysmartcard(String smartcard);
	
	@Modifying
	@Transactional
	@Query(value = " update smartcard_allocation set is_defective = false,allocation_date = now(),sub_id = :subid  where smartcard =:smartcard and box_id=:boxid", nativeQuery = true)
	int updateSmartAllocDefectiveStatus(String smartcard, String boxid,int subid);
	
	
	@Query(value = "select coalesce(count(smartcard),0) as count from smartcard_allocation where (sub_id is null or sub_id=0) and operator_id in :operatorid", nativeQuery = true)
	Integer getNotAllocatedCountByDistributor(List<Integer> operatorid);
	
	
}
