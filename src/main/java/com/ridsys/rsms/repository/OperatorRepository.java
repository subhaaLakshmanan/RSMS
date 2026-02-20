package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AllOpDTO;
import com.ridsys.rsms.DTO.LcoGroupDTO;
import com.ridsys.rsms.DTO.MonthwiseOperatorReport;
import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.DTO.OperatorDashboardActiveDTO;
import com.ridsys.rsms.DTO.OperatorDashboardBoxDTO;
import com.ridsys.rsms.DTO.OperatorDashboardTotalDTO;
import com.ridsys.rsms.DTO.OperatornameDTO;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.service.LcoLabelView;

import javax.persistence.LockModeType;
import javax.transaction.Transactional;

@Repository
public interface OperatorRepository extends JpaRepository<Operator, Integer> {

//	Operator findByOperatorid(int operatorid);
	Optional<Operator> findByOperatorid(int operatorid);

	@Query(value = "SELECT Operator_ID FROM operator WHERE user_id = :user_id", nativeQuery = true)
	Integer findIdByUsername(String user_id);
	
	@Query(value = "select COALESCE((SELECT operator_id FROM operator WHERE user_id =:user_id LIMIT 1), 0 ) AS id", nativeQuery = true)
	Integer findIdByUsername1(String user_id);

	Operator findByuserid(String userid);

	Boolean existsByUserid(String userid);

	Boolean existsByContactnumber1(String contactnumber);

	Boolean existsByMail(String mail);

	Boolean existsByOperatorid(int opid);

	@Query(value = "select count(operator_id) from operator where Contact_Number1=:mobilephone  and operator_id!=:opid", nativeQuery = true)
	Integer checkMobilenumber(String mobilephone, int opid);

	@Query(value = "select count(operator_id) from operator where Mail_ID=:email and operator_id!=:opid", nativeQuery = true)
	Integer checkEmailaddress(String email, int opid);

	@Query(value = "select count(operator_id) from operator where user_id=:userid and operator_id!=:opid", nativeQuery = true)
	Integer checkUserId(String userid, int opid);

	@Query(value = "select operator_name from operator where operator_id=:opid", nativeQuery = true)
	String findOperatorNameByOpid(int opid);

	@Modifying
	@Transactional
	@Query(value = "UPDATE operator set Isactive=:status WHERE operator_id=:opid", nativeQuery = true)
	void setActivePermission(int opid, boolean status);

	@Modifying
	@Transactional
	@Query(value = "UPDATE operator set is_online_payment=:status WHERE operator_id=:opid", nativeQuery = true)
	void setOnlinePaymentPermission(int opid, boolean status);

	@Query(value = "select coalesce(group_id,'0') as group_id from operator where operator_id=:opid", nativeQuery = true)
	String getGroupid(int opid);

	@Query(value = "select count(id) as count from smartcard_allocation where operator_id>0 and box_id=:boxid", nativeQuery = true)
	int getOpCount(String boxid);

	@Query(nativeQuery = true)
	List<OperatornameDTO> findByIsactive(String isactive);

	@Query(nativeQuery = true)
	List<OperatornameDTO> findByIsactiveDeactive();

	@Query(nativeQuery = true)
	List<OperatornameDTO> findAllByOperatorid(String isactive, int operatorid);

	@Query(value = "select * from operator where Isactive='true' and isfcas=0 order by Operator_Name", nativeQuery = true)
	List<Operator> getAllFcas();

	@Query(value = "select * from operator where Isactive='true' order by Operator_Name", nativeQuery = true)
	List<Operator> getAll();
	
	@Query(nativeQuery = true)
	List<OperatornameDTO>getAllOpListByIsactive();

	@Modifying
	@Transactional
	@Query(value = "update operator set group_id=:groupid where Operator_ID =:lcoid", nativeQuery = true)
	int updategroupid(String groupid, int lcoid);

	@Modifying
	@Transactional
	@Query(value = "UPDATE operator set balance=(balance + :amount) WHERE operator_id=:opid", nativeQuery = true)
	void creditBalance(int opid, double amount);

	@Modifying
	@Transactional
	@Query(value = "UPDATE operator set balance=(balance - :amount) WHERE operator_id=:opid", nativeQuery = true)
	Integer debitBalance(int opid, double amount);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT o FROM Operator o WHERE o.operatorid = :operatorid")
	Operator findByOperatorids(int operatorid);

	@Query(value = "select count(operator_id) from operator where lco_group_id=:lcogroupid and operator_id=:operatorid", nativeQuery = true)
	Integer checkLcoMemeberShip(int operatorid, int lcogroupid);

	@Query(nativeQuery = true)
	List<Operator> getOperatorListByOperatorid(String operatorlist);

	@Query(nativeQuery = true)
	List<Operator> getOperatorListByNotAvailableOperatorid(String operatorlist);

	@Query(nativeQuery = true)
	List<OperatorDTO> getOperatorlistByOperatorid(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDTO> getOperatorlistByOperatoridReception(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDTO> getAllOperatorList();

	@Query(nativeQuery = true)
	List<OperatorDTO> getAllOperatorListReception();

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select o from Operator o where o.operatorid=:operatorid")
	Operator getByOperatorid(int operatorid);

	@Query(value = "select*from operator where operator_id=:operatorid", nativeQuery = true)
	Operator getOperatorByOperatorId(int operatorid);

	@Modifying
	@Transactional
	@Query(value = "update operator set balance=:balance where operator_id=:operatorid", nativeQuery = true)
	int updateCreditBalance(double balance, int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDTO> getOperatorListByLcogroupId(int lcogroupid);

	@Query(nativeQuery = true)
	List<OperatorDTO> getOperatorListByLcogroupIdOplist(int lcogroupid, String oplist);

	@Modifying
	@Transactional
	@Query(value = "update operator set lco_group_id=:lcogroupid,lco_group_updated_date=now() where Operator_ID =:operatorid", nativeQuery = true)
	int updateLcogroupId(int operatorid, int lcogroupid);

	@Query(value = "select round(balance,2) as balance from operator where operator_id=:operatorid", nativeQuery = true)
	double getOperatorBalance(int operatorid);

	@Query(value = "select count(operator_id) as count from operator where balance > :lcoamount and operator_id=:operatorid", nativeQuery = true)
	int CheckOpertorBalanceForUpdation(int operatorid, double lcoamount);

	@Query(value = "select is_full_refund from operator where operator_id=:operatorid", nativeQuery = true)
	boolean checkIsfullRefund(int operatorid);

	@Query(value = "select count(operator_id) as count from operator where sub_discount_type=:discounttype and operator_id=:operatorid", nativeQuery = true)
	int getPackageWiseDiscount(int operatorid, int discounttype);

	@Query(value = "select count(operator_id) as count from operator where online_lco=1 and operator_id=:operatorid", nativeQuery = true)
	Integer checkIsOnlineOperator(int operatorid);

	@Query(nativeQuery = true)
	List<Operator> getLocalChannelOperatorList();

	@Modifying
	@Transactional
	@Query(value = "update operator set is_local=1 where Operator_ID =:operatorid", nativeQuery = true)
	int updateLocalChannelOperator(int operatorid);

	@Query(nativeQuery = true)
	List<Operator> getAllDistributorList();

	@Query(nativeQuery = true)
	List<Operator> getDistributorListByLcoGroupId(int lcogroupid);

	@Modifying
	@Transactional
	@Query(value = "update operator set isDistributor=:isdistributor where Operator_ID =:operatorid", nativeQuery = true)
	Integer UpdateDistributor(boolean isdistributor, int operatorid);

//	@Query(value="SELECT GROUP_CONCAT(lco_list,'') AS lcolist FROM operator",nativeQuery = true)
	@Query(value = "SELECT coalesce(GROUP_CONCAT(DISTINCT lco_list ORDER BY lco_list ASC),0) AS lcolist FROM operator WHERE lco_list IS NOT NULL AND lco_list != 0", nativeQuery = true)
	String getLcoList();

	@Query(nativeQuery = true)
	List<Operator> getDistributorListNotIndOpList(String oplist);

	@Query(nativeQuery = true)
	List<Operator> getDistributorListNotIndOperatorid(String oplist, int id);

	@Query(value = "select concat((if(lco_list is null,0,lco_list))) as lco_list from operator  where operator_id=:operatorid", nativeQuery = true)
	String getLcoListByOperatorid(int operatorid);

	@Query(nativeQuery = true)
	List<Operator> getAvailableDistributorListByOplist(String oplist);

	@Modifying
	@Transactional
	@Query(value = "update operator set lco_list=:oplist where Operator_ID =:operatorid", nativeQuery = true)
	Integer UpdateLcoList(String oplist, int operatorid);

	@Query(value = "select lco_group_id from operator where operator_id=:operatorid", nativeQuery = true)
	Integer getLcoGroupIdByOperatorId(int operatorid);

	@Modifying
	@Transactional
	@Query(value = "update operator set lco_group_id=:lcogroupid,lco_group_updated_date=now() where find_in_set(Operator_ID,:oplist)", nativeQuery = true)
	Integer UpdateLcoGroupIdByOplistAndLcogroupId(int lcogroupid, String oplist);

	@Query(nativeQuery = true)
	List<OperatorDTO> getDistributorMembershipListByLcogroupId(int lcogroupid);

	@Query(value = "SELECT IF((SELECT COUNT(*) FROM operator WHERE isDistributor = TRUE AND operator_id = :opid) > 0  OR (SELECT COUNT(*) FROM operator WHERE isDistributor = TRUE AND FIND_IN_SET(:opid, lco_list) > 0) > 0,TRUE,FALSE) AS result", nativeQuery = true)
	Integer checkIsDistributor(int opid);

	@Query(value = "SELECT CASE  WHEN EXISTS ( SELECT 1 FROM operator  WHERE isDistributor = TRUE  AND FIND_IN_SET(:opid, REPLACE(lco_list, ' ', '')) > 0) THEN TRUE ELSE FALSE  END AS result", nativeQuery = true)
	Integer checkIsDistributorUnderLco(int opid);

	@Query(value = "select coalesce((SELECT operator_id AS operatorid FROM operator WHERE FIND_IN_SET(:opid, REPLACE(lco_list, ' ', ''))),0) as operatorid", nativeQuery = true)
	Integer getDistributorId(int opid);

	@Query(value = "SELECT COALESCE((SELECT lco_group_id FROM operator WHERE operator_id = :opid),0) AS lco_group_id", nativeQuery = true)
	Integer getlcogroupid(int opid);

	@Query(nativeQuery = true)
	List<OperatorDTO> getOperatorEmptyDataByOperatorid(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarReceptionUseragentUptoThreeTotalReport(int operatorid);
	
	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarReceptionUseragentUptoThreeTotalReportDis(List<Integer> operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarReceptionUseragentFourTotalReport(int opid, String arealist);

	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarReceptionNewUseragentUptoThreeTotalReport(int operatorid);
	
	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarReceptionNewUseragentUptoThreeTotalReportDis(List<Integer> operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarReceptionNewUseragentFourTotalReport(int opid, String arealist);

	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarAllUseragentUptoThreeTotalReport(int operatorid);
	
	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarAllUseragentUptoThreeTotalReportDis(List<Integer> operatorid);
	

	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarAllUseragentFourTotalReport(int opid, String arealist);

	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarAllNewUseragentUptoThreeTotalReport(int operatorid);
	
	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarAllNewUserAdminReport(int operatorid);
	

	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarAllNewUseragentUptoThreeTotalReportDis(List<Integer> operatorid);


	@Query(nativeQuery = true)
	List<OperatorDashboardTotalDTO> getOperatorDashboarAllNewUseragentFourTotalReport(int opid, String arealist);

	@Query(nativeQuery = true)
	List<OperatorDashboardActiveDTO> getOpDashboardReceptionActivePackageReport(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardActiveDTO> getOpDashboardReceptionDeactivePackageReport(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardActiveDTO> getOpDashboardReceptionBlockReport(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardActiveDTO> getOpDashboardAllActivePackageReport(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardActiveDTO> getOpDashboardAllDeactivePackageReport(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardActiveDTO> getOpDashboardAllBlockReport(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardBoxDTO> getOpDashboardReceptionBoxInHand(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardBoxDTO> getOpDashboardReceptionTotalBox(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardBoxDTO> getOpDashboardAllBoxInHand(int operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardBoxDTO> getOpDashboardAllTotalBox(int operatorid);

	@Query(nativeQuery = true)
	List<AllOpDTO> getAllOprList();

	@Query(nativeQuery = true, value = "select op.Operator_ID,op.Operator_Name,op.Contact_Number1,op.Area,op.address,op.pincode,op.user_id,op.password,gm.group_name as groupname  from operator op join lco_group_master gm on gm.id=op.lco_group_id where op.Isactive='true' and op.isfcas=0")
	List<Map<String, Object>> getAllOperatorListReport();

	@Query(value = "select is_suspend  from operator where operator_id=:operatorid", nativeQuery = true)
	boolean getOperatorSuspend(int operatorid);

	@Query(value = "SELECT count(operator_id) as count FROM operator WHERE user_id = :user_id and password=:password", nativeQuery = true)
	Integer checkUsernamePassword(String user_id, String password);

	@Query(value = "select*from operator where user_id=:username", nativeQuery = true)
	Operator getOperatorByUserid(String username);

	@Query(value = "select coalesce(operator_id,0) as operator_id from operator where user_id=:username", nativeQuery = true)
	Integer getOperatorIdByUserid(String username);

	@Query(value = "select count(*) as count from area_mst where operator_id=:operatorid", nativeQuery = true)
	Integer getAreaCountByOpid(int operatorid);

//	@Query(nativeQuery = true)
//	List<Operator> getAllLcoListByOpid(String operatorid);
//	
	@Query(nativeQuery = true)
	List<OperatorDTO> getAllLcoListByOpid(List<Integer> operatorid);
	
	@Query(nativeQuery = true)
	List<OperatorDTO>getAllLcoListForWalletOpid(int operatorid);

	@Query(value = "select count(Operator_ID) as count from operator where password=:password and Operator_ID=:operatorid", nativeQuery = true)
	Integer checkOpPassword(int operatorid, String password);

	@Modifying
	@Transactional
	@Query(value = "update operator set is_discount=:isdiscount,sub_discount_type=:discounttype where Operator_ID =:operatorid", nativeQuery = true)
	Integer updateOpDiscounttype(int operatorid, boolean isdiscount, int discounttype);

	@Query(value = "select max(operator_id) as operator_id from operator", nativeQuery = true)
	Integer getMaxOpId();

	@Query(value = "select Operator_ID as Operator_ID,trim(UCASE(Operator_Name)) as Operator_Name,chipupdate_force,if(chipid_skip_date is null, 'not set',chipid_skip_date) chipid_skip_date from operator where Isactive='true' order by operator_id", nativeQuery = true)
	List<Map<String, Object>> getchipidForceOpListAll();

	@Query(value = "select Operator_ID as Operator_ID,trim(UCASE(Operator_Name)) as Operator_Name,chipupdate_force,if(chipid_skip_date is null, 'not set',chipid_skip_date) chipid_skip_date from operator where operator_id=:lcoid", nativeQuery = true)
	List<Map<String, Object>> getchipidForceListByOpid(int lcoid);

	@Query(value = "select if(model_list is null,'0',model_list) model_list from operator where operator_id=:operatorid", nativeQuery = true)
	String getModelListByOpid(int operatorid);

	@Query(nativeQuery = true)
	List<OperatornameDTO> findOpListByDisOpList(List<Integer> oplist);

	@Query(nativeQuery = true)
	List<OperatornameDTO> findOpListByOpid(int operatorid);

	@Modifying
	@Transactional
	@Query(value = "update operator set lco_group_id=1,lco_group_updated_date=now() where Operator_id in :oplist", nativeQuery = true)
	Integer updateLcoMembership(List<Integer> oplist);

	@Query(value = "select Operator_Name from operator where Operator_Id=:operatorid", nativeQuery = true)
	String getOpertornameByOpid(int operatorid);

	@Query(value = "select count(*) as count from operator where operator_id=:operatorid and isDistributor=true", nativeQuery = true)
	Integer checkDistributor(int operatorid);

	@Query(value = "select*from operator where hybrid_id=:hybridid", nativeQuery = true)
	Operator getOperatorByHybridId(Long hybridid);

	@Query(value = "select mso_id from operator where operator_id=:opid", nativeQuery = true)
	Integer getCancelDaysByopid(int opid);

	@Query(value = "select*from operator where Contact_Number1=:mobileno", nativeQuery = true)
	Operator getByMobileno(Long mobileno);

	@Query(value = "select hybrid_id from operator where operator_id=:operatorid", nativeQuery = true)
	Long getHybrididByOpid(int operatorid);

	@Query(value = "SELECT * FROM operator o WHERE (:operatorname IS NULL OR LOWER(o.operator_name) LIKE LOWER(CONCAT('%', :operatorname, '%')))", countQuery = "SELECT COUNT(*) FROM operator o WHERE (:operatorname IS NULL OR LOWER(o.operator_name) LIKE LOWER(CONCAT('%', :operatorname, '%')))", nativeQuery = true)
	Page<Operator> searchOperators(@Param("operatorname") String operatorname, Pageable pageable);

	@Query(nativeQuery = true)
	List<MonthwiseOperatorReport> getMonthwiseLcoReport(String fromdate, String todate, int operatorid);

	@Query(value = "select coalesce((select count(*) as count from operator where Contact_Number1=:mobileno),0) as count", nativeQuery = true)
	Integer getCountByMobileno(Long mobileno);
	
	@Query(value="SELECT operator_id AS operatorid, operator_name AS operatorname, lco_label AS lcolabel from operator where lco_label is not null and lco_label!=''",nativeQuery = true)
	List<LcoLabelView>getLcoLablellist();

	@Query(nativeQuery = true)
	List<OperatorDashboardActiveDTO> getOpDashboardReceptionActivePackageReportDis(List<Integer> operatorid);

	@Query(nativeQuery = true)
	List<OperatorDashboardActiveDTO> getOpDashboardReceptionDeactivePackageReportDis(List<Integer> operatorid);
	
	@Query(nativeQuery = true)
	List<OperatorDashboardActiveDTO> getOpDashboardReceptionBlockReportDis(List<Integer> operatorid);
	
	@Query(nativeQuery = true)
	List<OperatorDashboardBoxDTO> getOpDashboardReceptionTotalBoxDis(List<Integer> operatorid);
	
	@Query(nativeQuery = true)
	List<Operator> getStreamingOperator();
	
}
