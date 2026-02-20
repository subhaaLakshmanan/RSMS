package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AreaChangeDTO;
import com.ridsys.rsms.DTO.BlockReportDTO;
import com.ridsys.rsms.DTO.DashboardBlockDTO;
import com.ridsys.rsms.DTO.DashboardCustomerBoxDTO;
import com.ridsys.rsms.DTO.DashboardDTO;
import com.ridsys.rsms.DTO.DashboardLcoBoxDTO;
import com.ridsys.rsms.DTO.DashboardMsoDTO;
import com.ridsys.rsms.DTO.DashboardNewDTO;
import com.ridsys.rsms.DTO.DashboardNotExpiryDTO;
import com.ridsys.rsms.DTO.LcoChangeDTO;
import com.ridsys.rsms.DTO.MonthwiseLcoActivationCountDTO;
import com.ridsys.rsms.DTO.OpDashboardProductWiseDTO;
import com.ridsys.rsms.DTO.PairedBoxReportDTO;
import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberCurrentPackDTO;
import com.ridsys.rsms.DTO.SubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberListDTO;
import com.ridsys.rsms.DTO.SubscriberNameDTO;
import com.ridsys.rsms.DTO.SuspendReportDTO;
import com.ridsys.rsms.DTO.TotalReportDTO;
import com.ridsys.rsms.DTO.UserData;
import com.ridsys.rsms.models.SubscriberMst;

import javax.transaction.Transactional;

@Repository
public interface SubscriberMstRepository extends JpaRepository<SubscriberMst, Integer> {
	int findAreaIdById(int id);

	double findLcoCommissionById(int id);

	@Query(value = "select count(id) as count from subscriber_mst where email=:email", nativeQuery = true)
	int getCountByEmail(String email);

	@Query(value = "select coalesce((select count(id) as count from subscriber_mst where mobile_no=:mobile),0) as count", nativeQuery = true)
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
	List<SubscriberListDTO> getNewSubscriberListReception();

	@Query(nativeQuery = true)
	List<SubscriberListDTO> getNewSubscriberListAll();

	@Query(value = "select*from subscriber_mst", nativeQuery = true)
	List<SubscriberMst> getSubscriberlist();

	@Query(nativeQuery = true)
	List<SubscriberListDTO> getActiveSubscriberListReception();

	@Query(nativeQuery = true)
	List<SubscriberListDTO> getActiveSubscriberListAll();

	@Query(nativeQuery = true)
	List<SubscriberListDTO> getDeactiveSubscriberListReception();

	@Query(nativeQuery = true)
	List<SubscriberListDTO> getDeactiveSubscriberListAll();

	@Query(nativeQuery = true)
	List<SubscriberListDTO> getSuspendSubscriberListReception();

	@Query(nativeQuery = true)
	List<SubscriberListDTO> getSuspendSubscriberListAll();

	@Query(nativeQuery = true)
	List<SubscriberListDTO> getBlockSubscriberListReception();

	@Query(nativeQuery = true)
	List<SubscriberListDTO> getBlockSubscriebrListAll();
	
	
	@Query(nativeQuery = true)
	List<SubscriberListDTO> getInactiveSubscriebrListReception();
	
	
	@Query(nativeQuery = true)
	List<SubscriberListDTO> getInactiveSubscriebrListAll();
	
	
	@Query(nativeQuery = true)
	List<SubscriberListDTO> getAllSubscriebrList();
	
		

	@Query(nativeQuery = true)
	List<SubscriberMst> getSublistByOperatorid(int opid);
	
	@Query(nativeQuery = true)
	SubscriberMst getSubById(int subid);
	
	@Query(nativeQuery = true)
	SubscriberMst getSubByHybridId(Long hybridid);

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
	
	@Query(nativeQuery = true)
	SubscriberMst getUpdateSubscriberDetails(int subid);
	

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
	List<SubscriberNameDTO> getSubscriberidByOperatorid(int operatorid);
	
	@Query(nativeQuery = true)
	List<SubscriberNameDTO> getSubscriberidByOperatoridExceptsubid(int operatorid,int subid);

	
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
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatorid(List<Integer> operatorid);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaId(List<Integer> operatorid,int areaid);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdAndStreetId(List<Integer> operatorid,int areaid,int streetid);
	
	@Query(nativeQuery = true)
	List<AreaChangeDTO>getAreaChangeListByOperatorId(List<Integer> operatorid);
	
	@Query(nativeQuery = true)
	List<AreaChangeDTO>getAreaChangeListByOperatorIdAreaid(int operatorid,List<Integer> areaid);
	
	@Query(value = "select count(id) as count from subscriber_mst where email=:email and id!=:id", nativeQuery = true)
	int getCountByEmailAndId(String email,int id);
	
	@Query(nativeQuery = true)
	List<DashboardDTO>getDashboardReceptionActiveOrDeactiveReport(int status);
	
	@Query(nativeQuery = true)
	List<DashboardDTO>getDashboardAllActiveOrDeactiveReport(int status);
	
	
	@Query(nativeQuery = true)
	List<DashboardNewDTO>getDashboardReceptionNewReport();
	
	@Query(nativeQuery = true)
	List<DashboardNewDTO>getDashboardAllNewReport();
	
	@Query(nativeQuery = true)
	List<DashboardNotExpiryDTO>getDashboardReceptionNotExpiryReport();
	
	@Query(nativeQuery = true)
	List<DashboardNotExpiryDTO>getDashboardAllNotExpiryReport();
	
	@Query(nativeQuery = true)
	List<DashboardNotExpiryDTO>getDashboardReceptionExpiryReport();
	
	@Query(nativeQuery = true)
	List<DashboardNotExpiryDTO>getDashboardAllExpiryReport();
	
	@Query(nativeQuery = true)
	List<DashboardBlockDTO>getDashboardReceptionBlockReport();
		
	@Query(nativeQuery = true)
	List<DashboardBlockDTO>getDashboardAllBlockReport();
	
	@Query(nativeQuery = true)
	List<DashboardMsoDTO>getDashboardReceptionMsoBoxReport();
	
	@Query(nativeQuery = true)
	List<DashboardMsoDTO>getDashboardAllMsoBoxReport();
	
	@Query(nativeQuery = true)
	List<DashboardLcoBoxDTO>getDashboardReceptionLcoBoxReport();
	
	
	@Query(nativeQuery = true)
	List<DashboardLcoBoxDTO>getDashboardAllLcoBoxReport();
	
	@Query(nativeQuery = true)
	List<DashboardCustomerBoxDTO>getDashboardReceptionCustomerBoxReport();
	
	
	@Query(nativeQuery = true)
	List<DashboardCustomerBoxDTO>getDashboardAllCustomerBoxReport();
	
	@Query(nativeQuery = true)
	List<OpDashboardProductWiseDTO> getBaseProductwiseSubscriberByOperatorid(int operatorid);
	
	@Query(nativeQuery = true)
	List<OpDashboardProductWiseDTO> getAddonProductwiseSubscriberByOperatorid(int operatorid);
	
	@Query(nativeQuery = true)
	List<OpDashboardProductWiseDTO> getAlacarteProductwiseSubscriberByOperatorid(int operatorid);
	
	@Query(nativeQuery = true)
	List<TotalReportDTO> getTotalSmartcardReportReception();
	
	@Query(nativeQuery = true)
	List<TotalReportDTO> getTotalSmartcardReportAll();
	
	@Query(nativeQuery = true)
	List<PairedBoxReportDTO> getAllPairedBoxReport();
	
	@Query(nativeQuery = true)
	List<BlockReportDTO> getAllBlockReport();
	
	@Query(nativeQuery = true)
	List<SuspendReportDTO>getSuspendReportReception(String date);
	
	@Query(nativeQuery = true)
	List<SuspendReportDTO>getSuspendReportAll(String date);
	
//	@Query(nativeQuery = true)
//	List<SuspendReportDTO> getSuspendReportReceptionFromdateTodate(String fromdate,String todate);
//	
//	@Query(nativeQuery = true)
//	List<SuspendReportDTO> getSuspendReportAllFromdateTodate(String fromdate,String todate);
	
	
	@Query(nativeQuery = true)
	List<SuspendReportDTO> getSuspendHistoryReportFrAndToDate(String fromdate, String todate);
	
	@Query(nativeQuery = true)
	List<SuspendReportDTO>getSuspendHisReportReceptionFromdateTodate(String fromdate,String todate);
	
	@Query(nativeQuery = true)
	List<SuspendReportDTO>getSuspendHisReportAllFromdateTodate(String fromdate,String todate);
	
	@Query(nativeQuery = true)
	List<SuspendReportDTO>getSuspendHisReportReceptionSmartcardFromdateTodate(String fromdate,String todate,String smartcard);
	
	@Query(nativeQuery = true)
	List<SuspendReportDTO>getSuspendHisReportAllSmartcardFromdateTodate(String fromdate,String todate,String smartcard);
	
	@Query(nativeQuery = true)
	List<SubscriberCurrentPackDTO>getCurrentPackByOpidPackid(int operatorid,int packid);
	
	@Query(nativeQuery = true)
	List<SubscriberCurrentPackDTO>getCurrentAddonPackByOpidPackid(int operatorid,int packid);
	
	@Query(nativeQuery = true)
	List<SubscriberCurrentPackDTO>getCurrentAlacartePackByOpidPackid(int operatorid,int packid);
	
	@Modifying
	@Transactional
	@Query(value = "update subscriber_mst set  email=:email  where id=:id", nativeQuery = true)
	int updateemail(String email, int id);

	@Query(value="select smartcard from subscriber_accounts where smartcard like :searchname limit 25",nativeQuery = true)
	List<String> getSearchSmartcard(String searchname);

	
	@Modifying
	@Transactional
	@Query(value="update subscriber_mst set balance=:amount where id =:subid",nativeQuery = true)
	Integer creditBalance(double amount,int subid);
	
	@Query(value = "select operator_id from subscriber_mst where  id=:subid", nativeQuery = true)
	Integer findOperatorIdBySubid(int subid);
	
	@Query(value="SELECT coalesce(COUNT(sp.smartcard),0) AS count FROM smartcard_package AS sp JOIN subscriber_accounts AS sa ON sp.smartcard = sa.smartcard JOIN subscriber_mst AS sm ON sa.sub_id = sm.id WHERE sa.status = 1 AND sm.operator_id = :operatorid AND DATE(sp.expiry_date) = date(date_add(now(),interval :days day)) AND sa.suspend_status = 0",nativeQuery = true)
	Integer getExpiryCountByOpidDay(int operatorid,int days);
	
	@Query(value="select count(subscriber_accounts.smartcard) as count from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on  street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype where  subscriber_mst.is_delete=false  and subscriber_accounts.suspend_status=1 and subscriber_accounts.isblock_box=0 and cm.isactive=1 and subscriber_mst.operator_id=:operatorid order by subscriber_mst.customer_name",nativeQuery = true)
	Integer getSuspendCountByOpid(int operatorid);
	
	@Query(nativeQuery = true)
	SubscriberListDTO getSuspendDetailsByOpid(int operatorid);
	
	@Query(value="select coalesce(count(sa.smartcard),0) as count from subscriber_accounts as sa join subscriber_mst as sm on sm.id=sa.sub_id join cas_master cm on cm.id=sa.castype where  sm.operator_id=:operatorid and sa.isblock_box=0 and  sa.suspend_status=0 and  status=1",nativeQuery = true)
	Integer getActiveStatusCount(int operatorid);
	
	@Query(value="select count(sa.smartcard) as count from subscriber_accounts as sa join subscriber_mst as sm on sm.id=sa.sub_id join cas_master cm  on cm.id=sa.castype where  sm.operator_id=:operatorid and sa.isblock_box= false and status=2",nativeQuery = true)
	Integer getDectiveStatusCount(int operatorid);
	
	@Query(value="SELECT COUNT(id) AS count FROM subscriber_mst sm WHERE sm.operator_id =:operatorid AND NOT EXISTS (SELECT 1 FROM subscriber_accounts sa WHERE sa.sub_id = sm.id)",nativeQuery = true)
	Integer getNewSubscriberCountByOpid(int operatorid);
	
	@Query(value="select sa.sub_id as id,sm.customer_name as customername,sm.mobile_no as mobileno,am.name as areaname,sm.address,sa.smartcard,sa.boxid,sa.activation_date as activationdate,sp.expiry_date as expirydate,pm.product_name as productname,cm.cas_name  as casname,'Suspended' as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid from smartcard_package as sp join package_master as pm on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type join area_mst am on am.id=sm.area_id where sm.operator_id in :operatorid and sa.suspend_status=1 and sa.isblock_box=false",nativeQuery = true)
	List<Map<String, Object>>getSuspendListByOpid(List<Integer> operatorid);
	
	@Query(value="select sm.id,sm.customer_name as customername,sm.mobile_no as mobileno,sm.address, am.name as areaname,sa.smartcard,sa.boxid,sa.activation_date as activationdate,sp.expiry_date as expirydate,cm.cas_name as casname,case  when sa.status=1 and sp.expiry_date<now() then 'Expired' when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid,pm.product_name as productname from subscriber_accounts as sa  join subscriber_mst as sm on sm.id=sa.sub_id  join cas_master cm on cm.id=sa.castype left join smartcard_package sp on sp.smartcard=sa.smartcard left join package_master pm on pm.id=sp.package_id join area_mst am on am.id=sm.area_id where  sm.operator_id in :operatorid and sa.isblock_box=0 and  sa.suspend_status=0 and  status=1",nativeQuery = true)
	List<Map<String, Object>>getActiveStatusSubListByOpid(List<Integer> operatorid);
	
	@Query(value="select sm.id,sm.customer_name as customername,sm.mobile_no as mobileno,sm.address, am.name as areaname,sa.smartcard,sa.boxid,sa.activation_date as activationdate,sp.expiry_date as expirydate,cm.cas_name as casname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid,pm.product_name as productname from subscriber_accounts as sa left join subscriber_mst as sm on sm.id=sa.sub_id left join cas_master cm on cm.id=sa.castype left join smartcard_package sp on sp.smartcard=sa.smartcard join area_mst am on am.id=sm.area_id join package_master pm on pm.id=sp.package_id where  sm.operator_id in :operatorid and sa.isblock_box=0 and  status=2",nativeQuery = true)
	List<Map<String, Object>>getDeactiveStatusSubListByOpid(List<Integer> operatorid);
	
	@Query(value="select rl.reference_id as smartcard,coalesce(sm.customer_name,'-') as customername,coalesce(sm.mobile_no,'-') as mobileno,sa.boxid as boxid,sm.address as address,sm.area_id from recharge_log as rl,subscriber_accounts sa,subscriber_mst sm where rl.operator_id=:operatorid and sm.id=sa.sub_id and sa.smartcard=rl.reference_id and (date(rl.transaction_date) BETWEEN :fromdate AND :todate) group by rl.reference_id order by rl.id desc",nativeQuery = true)
	List<Map<String, Object>> getTodayRechargeListByOpidFromdateTodate(int operatorid,String fromdate,String todate);
	
	@Query(value="WITH RankedRows AS (SELECT rl.reference_id AS smartcard, coalesce(sm.customer_name,'-') AS customername, coalesce(sm.mobile_no,'-') AS mobileno, sa.boxid AS boxid, sm.address AS address, am.name as areaname,ROW_NUMBER() OVER (PARTITION BY rl.reference_id ORDER BY rl.id DESC) AS row_num FROM recharge_log AS rl JOIN subscriber_accounts sa ON  sa.smartcard = rl.reference_id JOIN subscriber_mst sm ON sm.id = sa.sub_id join area_mst am on am.id=sm.area_id WHERE rl.operator_id = :operatorid AND (DATE(rl.transaction_date) BETWEEN :fromdate AND :todate) AND FIND_IN_SET(CASE WHEN rl.extra3 IS NULL OR rl.extra3 = '' OR rl.extra3 = 'NULL' THEN 0  ELSE rl.extra3 END, :useragent))SELECT smartcard, customername, mobileno, boxid, address, areaname FROM RankedRows WHERE row_num = 1 ORDER BY smartcard",nativeQuery = true)
	List<Map<String, Object>>getTodayRechargeListByOpidFromdateTodateUseragent(int operatorid,String fromdate,String todate,String useragent);
	
	@Query(value="SELECT sm.id,sm.customer_name as customername,sm.mobile_no as mobileno,sm.address,am.name as areaname,sa.smartcard,sa.boxid,pm.product_name as productname,sp.expiry_date as expirydate,cm.cas_name as casname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid FROM smartcard_package AS sp JOIN subscriber_accounts AS sa ON sp.smartcard = sa.smartcard JOIN subscriber_mst AS sm ON sa.sub_id = sm.id join package_master pm on pm.id=sp.package_id join cas_master cm on cm.id=pm.cas_type join area_mst am on am.id=sm.area_id WHERE sa.status = 1 AND sm.operator_id in :operatorid AND DATE(sp.expiry_date) = date(date_add(now(),interval :days day)) AND sa.suspend_status = 0 and sa.isblock_box=false",nativeQuery = true)
	List<Map<String, Object>> getExpirysublistOpidDays(List<Integer> operatorid,int days);
	
	@Query(value="select subscriber_mst.id,subscriber_mst.customer_name as customername,subscriber_mst.email,coalesce(subscriber_mst.user_name,'-') as username,coalesce(subscriber_mst.password,'-') as password,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,'New' as statusdisplay,CAST(COALESCE(subscriber_mst.hybrid_id, 0) AS CHAR) AS hybridid from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id  where subscriber_mst.is_delete=false and subscriber_mst.operator_id in :operatorid AND NOT EXISTS (SELECT 1 FROM subscriber_accounts sa WHERE sa.sub_id = subscriber_mst.id)  order by connection_date desc",nativeQuery = true)
	List<Map<String, Object>>getNewSubscriberlistByOpid(List<Integer> operatorid);
	
	@Query(value="select subscriber_mst.id,customer_name as customername,subscriber_mst.address,mobile_no as mobileno,email,subscriber_accounts.smartcard as smartcard,subscriber_accounts.boxid,area_mst.name as areaname,street_mst.name as streetname,op.operator_name as operatorname,case when subscriber_accounts.status=1 then 'Active'  when subscriber_accounts.status=2 and not isblock_box then 'Deactive' when subscriber_accounts.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(subscriber_accounts.activation_date,'-') as activationdate,coalesce(sp.expiry_date,'-') as expirydate,CAST(COALESCE(subscriber_mst.hybrid_id, 0) AS CHAR) AS hybridid from subscriber_mst join street_mst on street_mst.id=subscriber_mst.street_id join area_mst on area_mst.id=subscriber_mst.area_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join operator op on op.operator_id=subscriber_mst.operator_id left join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard where subscriber_mst.operator_id in :operatorid",nativeQuery = true)
	List<Map<String, Object>>getAreachangeListByOpid(List<Integer> operatorid);
	
	@Query(value="select sm.id,sa.smartcard,sa.sub_id,sa.boxid,sm.address,sm.customer_name as customername,pm.product_name,sm.mobile_no as mobileno,sp.expiry_date as expirydate,cm.cas_name  as cas_name,am.name as areaname,sa.activation_date as activationdate,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid from smartcard_package as sp join package_master as pm on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type join area_mst am on am.id=sm.area_id where  sp.expiry_date>now() and sm.operator_id in :operatorid and sa.status=1 and sa.suspend_status=0 and  sa.isblock_box=false order by sp.expiry_date desc",nativeQuery = true)
	List<Map<String, Object>>getActiveSubscriptionListByOpid(List<Integer> operatorid);
	
	@Query(value="select sm.id,sa.smartcard,sa.sub_id,sa.boxid,sm.address,sm.customer_name as customername,pm.product_name,sm.mobile_no as mobileno,sp.expiry_date as expirydate,cm.cas_name  as cas_name,am.name as areaname,sa.activation_date as activationdate,case when sa.status=1 and sp.expiry_date<now() then 'Expired' when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid  from smartcard_package as sp join package_master as pm on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type join area_mst am on am.id=sm.area_id  where  sp.expiry_date<now() and sm.operator_id in :operatorid and sa.status=1 and sa.suspend_status=0 and sa.isblock_box=false order by sp.expiry_date desc",nativeQuery = true)
	List<Map<String, Object>> getDeactiveSubscriptionListByOpid(List<Integer> operatorid);
	
	
	@Query(value="select count(subscriber_accounts.smartcard) as count from subscriber_mst join street_mst on street_mst.id=subscriber_mst.street_id join area_mst on area_mst.id=subscriber_mst.area_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id where subscriber_mst.operator_id=:operatorid",nativeQuery = true)
	Integer getAreaCountByOpid(int operatorid);
	
	@Query(value="select sm.id,sm.customer_name,sm.mobile_no,amt.name area_name,smt.name street_name,sa.smartcard,sa.boxid,cm.cas_name,sm.area_id from subscriber_mst as sm join subscriber_accounts as sa on sa.sub_id=sm.id join area_mst amt on amt.id=sm.area_id join street_mst smt on smt.id=sm.street_id join cas_master cm on cm.id=sa.castype where sm.operator_id=:operatorid",nativeQuery = true)
	List<Map<String, Object>>getDiscountSubscriberListByOpid(int operatorid);
	
	@Query(value = "select sm.* from subscriber_mst sm, ,subscriber_accounts sa,area_mst am,operator op where sa.sub_id=sm.id and sa.smartcard=:smartcard and am.id=sm.area_id and sm.operator_id=op.operator_id",nativeQuery = true)
	SubscriberMst getBysmartcard(String smartcard);
	
	@Query(value="select Operator_ID,ucase(Operator_Name) as Operator_Name,op.contact_number1,op.created_date,op.address,opc.count as opcount,clc.count as ccount from operator op,(select sm.operator_id as opid,count(sa.smartcard) as count from subscriber_mst sm,subscriber_accounts sa where sa.sub_id=sm.id and date(sa.activation_date)<:fromdate and sa.status!=0 and sm.operator_id=:operatorid group by sm.operator_id) as opc,(select sm.operator_id as opid,count(sa.smartcard) as count from subscriber_mst sm,subscriber_accounts sa where sa.sub_id=sm.id and date(sa.activation_date)<=:todate and sa.status!=0 and sm.operator_id=:operatorid group by sm.operator_id) as clc where op.operator_id=opc.opid and op.operator_id=clc.opid and op.operator_id=:operatorid",nativeQuery = true)
	List<Map<String, Object>>getMonthiWiseActiveCount(int operatorid,String fromdate,String todate);
	
	@Query(value="select count(sp.smartcard)  as  count from smartcard_package as sp ,subscriber_accounts as sa,subscriber_mst as sm where sp.expiry_date>now() and sa.isblock_box=false and sa.suspend_status=0 and sa.status=1   and sa.sub_id=sm.id and sm.area_id in :areaid and sa.smartcard=sp.smartcard",nativeQuery = true)
	Integer getSublcoActiveSubscriptionCount(List<Integer> areaid);
	
	@Query(value="select count(sp.smartcard)  as  count from smartcard_package as sp ,subscriber_accounts as sa,subscriber_mst as sm where sp.expiry_date<now() and  sa.isblock_box=false and sa.sub_id=sm.id and sm.area_id in :areaid and sa.smartcard=sp.smartcard and  sa.suspend_status=0 and sa.status=1",nativeQuery=true)
	Integer getSublcoDeactiveSubscriptionCount(List<Integer> areaid);
	
	@Query(value="select count(sa.smartcard) as count from subscriber_accounts as sa ,subscriber_mst as sm where sm.id=sa.sub_id and sm.area_id in :areaid and sa.suspend_status=1",nativeQuery = true)
	Integer getSublcoSuspendCount(List<Integer> areaid);
	
	@Query(value="select count(sp.smartcard) as count from smartcard_package as sp , subscriber_accounts as sa ,subscriber_mst as sm where sm.id=sa.sub_id and sa.suspend_status=0 and sp.smartcard=sa.smartcard and sa.status=1 and sm.area_id in :areaid and date(sp.expiry_date) like :date",nativeQuery = true)
	Integer getSublcoTodayOrTomorrowExpiryCount(List<Integer> areaid,String date);
	
	@Query(value="select sa.smartcard,sa.boxid,coalesce(sm.user_name,'-') as username,coalesce(sm.mobile_no,'-') as mobileno,sm.customer_name as customername,sm.id,sm.address,coalesce(sm.password,'-') as password,coalesce(sm.email,'-') as email,sm.is_lock as islock,stm.name as streetname,op.Operator_Name as operatorname,am.name as areaname from subscriber_mst sm join area_mst am on am.id=sm.area_id join street_mst stm on stm.id=sm.street_id join operator op on op.operator_id=sm.operator_id join subscriber_accounts sa on sa.sub_id=sm.id where sa.status=0  and sm.is_delete=false and sm.operator_id=:operatorid and sm.area_id in :areaid  order by connection_date desc",nativeQuery = true)
	List<Map<String, Object>> getSublcoFirstTimeActivationList(List<Integer> areaid,int operatorid);
	
	
	@Query(value="select coalesce(sm.balance,'-') as subbalance, sm.id,sm.customer_name as customername,  sm.operator_id as operatorid, coalesce(sm.email,'-') as email,coalesce(sm.user_name,'-') as username, coalesce(sm.password,'-') as password,sm.is_lock, sm.address, coalesce(sm.mobile_no,'-') as mobileno, smt.name as streetname, op.Operator_Name as operatorname, amt.name as areaname from subscriber_mst sm join area_mst amt on amt.id=sm.area_id join street_mst smt on smt.id=sm.street_id join operator op on op.operator_id=sm.operator_id where sm.is_delete=false and sm.area_id in :areaid order by connection_date desc",nativeQuery = true)
	List<Map<String, Object>>getSublcoAllSubscriberlist(List<Integer> areaid);
	
	@Query(value="select sm.id,sm.customer_name as customername,sm.operator_id as operatorid,coalesce(sm.email,'-') as email,coalesce(sm.user_name,'-') as username,coalesce(sm.password,'-') as password,sm.is_lock as islock,sm.address,coalesce(sm.mobile_no,'-') as mobileno,stm.name as streetname,op.Operator_Name as operatorname,am.name as areaname,'New' as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid from subscriber_mst sm join area_mst am on am.id=sm.area_id join street_mst stm on stm.id=sm.street_id join operator  op on op.operator_id=sm.operator_id join retailer_master rm on rm.operator_id=sm.operator_id where sm.is_delete=false and sm.area_id in :areaid and sm.operator_id=:operatorid and rm.area_id=sm.area_id AND NOT EXISTS (SELECT 1 FROM subscriber_accounts sa WHERE sa.sub_id = sm.id) group by sm.id order by connection_date desc",nativeQuery = true)
	List<Map<String, Object>>getSublcoNewSubscriberList(List<Integer> areaid,int operatorid);
	
	
	@Query(value="select sm.id,sa.smartcard,sa.sub_id,sa.boxid,sm.address,sm.customer_name as customername,pm.product_name,sm.mobile_no as mobileno,sp.expiry_date as expirydate,cm.cas_name  as cas_name,am.name as areaname,sa.activation_date as activationdate,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid from smartcard_package as sp join package_master as pm on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type join area_mst am on am.id=sm.area_id where  sp.expiry_date>now() and sm.operator_id=:operatorid and sa.status=1 and sa.suspend_status=0 and  sa.isblock_box=false and sm.area_id in :areaid order by sp.expiry_date desc",nativeQuery = true)
	List<Map<String, Object>>getSublcoActiveSubscriptionList(List<Integer> areaid,int operatorid);
	
	@Query(value="select sm.id,sa.smartcard,sa.sub_id,sa.boxid,sm.address,sm.customer_name as customername,pm.product_name,sm.mobile_no as mobileno,sp.expiry_date as expirydate,cm.cas_name  as cas_name,am.name as areaname,sa.activation_date as activationdate,case  when sa.status=1 and sp.expiry_date<now() then 'Expired' when sa.status=1 then 'Active'   when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid  from smartcard_package as sp join package_master as pm on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type join area_mst am on am.id=sm.area_id  where  sp.expiry_date<now() and sm.operator_id=:operatorid and sa.status=1 and sa.suspend_status=0 and sa.isblock_box=false and sm.area_id in :areaid order by sp.expiry_date desc",nativeQuery = true)
	List<Map<String, Object>>getSublcoDeactiveSubscriptionList(List<Integer> areaid,int operatorid);
	
	@Query(value="select sa.sub_id as id,sm.customer_name as customername,sm.mobile_no as mobileno,am.name as areaname,sm.address,sa.smartcard,sa.boxid,sa.activation_date as activationdate,sp.expiry_date as expirydate,pm.product_name as productname,cm.cas_name  as casname,'Suspended' as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid from smartcard_package as sp join package_master as pm on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type join area_mst am on am.id=sm.area_id where sm.operator_id=:operatorid and sa.suspend_status=1 and sm.area_id in :areaid and sa.isblock_box=false",nativeQuery = true)
	List<Map<String, Object>>getSublcoSuspendList(List<Integer> areaid,int operatorid);
	
	@Query(value="select sm.id,sm.customer_name as customername,sm.mobile_no as mobileno,sm.address, am.name as areaname,sa.smartcard,sa.boxid,sa.activation_date as activationdate,sp.expiry_date as expirydate,cm.cas_name as casname,case  when sa.status=1 and sp.expiry_date<now() then 'Expired' when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid from subscriber_accounts as sa left join subscriber_mst as sm on sm.id=sa.sub_id left join cas_master cm on cm.id=sa.castype left join smartcard_package sp on sp.smartcard=sa.smartcard join area_mst am on am.id=sm.area_id where  sm.operator_id=:operatorid and sa.isblock_box=0 and  sa.suspend_status=0 and  status=1 and sm.area_id in :areaid",nativeQuery = true)
	List<Map<String, Object>> getSublcoActiveList(List<Integer> areaid,int operatorid);
	
	@Query(value="select sm.id,sm.customer_name as customername,sm.mobile_no as mobileno,sm.address, am.name as areaname,sa.smartcard,sa.boxid,sa.activation_date as activationdate,sp.expiry_date as expirydate,cm.cas_name as casname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid from subscriber_accounts as sa left join subscriber_mst as sm on sm.id=sa.sub_id left join cas_master cm on cm.id=sa.castype left join smartcard_package sp on sp.smartcard=sa.smartcard join area_mst am on am.id=sm.area_id where  sm.operator_id=:operatorid and sa.isblock_box=0 and  status=2 and sm.area_id in :areaid",nativeQuery = true)
	List<Map<String, Object>>getSublcoDeactiveList(List<Integer> areaid,int operatorid);
	
	@Query(value="SELECT sm.id,sm.customer_name as customername,sm.mobile_no as mobileno,sm.address,am.name as areaname,sa.smartcard,sa.boxid,pm.product_name as productname,sp.expiry_date as expirydate,cm.cas_name as casname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid FROM smartcard_package AS sp JOIN subscriber_accounts AS sa ON sp.smartcard = sa.smartcard JOIN subscriber_mst AS sm ON sa.sub_id = sm.id join package_master pm on pm.id=sp.package_id join cas_master cm on cm.id=pm.cas_type join area_mst am on am.id=sm.area_id WHERE sa.status = 1 AND sm.operator_id =:operatorid AND DATE(sp.expiry_date) = date(date_add(now(),interval :days day)) AND sa.suspend_status = 0 and sa.isblock_box=false and sm.area_id in :areaid",nativeQuery = true)
	List<Map<String, Object>>getSublcoTodayOrTomorrowExpiryList(List<Integer>areaid,int operatorid,int days);
	
	@Query(value="select subscriber_mst.id,customer_name as customername,subscriber_mst.address,mobile_no as mobileno,email,subscriber_accounts.smartcard as smartcard,subscriber_accounts.boxid,area_mst.name as areaname,street_mst.name as streetname,op.operator_name as operatorname,case when subscriber_accounts.status=1 then 'Active'  when subscriber_accounts.status=2 and not isblock_box then 'Deactive' when subscriber_accounts.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(subscriber_accounts.activation_date,'-') as activationdate,coalesce(sp.expiry_date,'-') as expirydate,CAST(COALESCE(subscriber_mst.hybrid_id, 0) AS CHAR) AS hybridid from subscriber_mst join street_mst on street_mst.id=subscriber_mst.street_id join area_mst on area_mst.id=subscriber_mst.area_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join operator op on op.operator_id=subscriber_mst.operator_id left join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join retailer_master rm where subscriber_mst.operator_id=:operatorid and subscriber_mst.operator_id=rm.operator_id and rm.area_id in :areaid and subscriber_mst.area_id=rm.area_id",nativeQuery = true)
	List<Map<String, Object>>getSublcoArechangeList(List<Integer>areaid,int operatorid);
	
	@Query(value="select coalesce(area_id,0) from subscriber_mst where id=:subid",nativeQuery = true)
	Integer getAreaid(int subid);
	
	@Query(value="select*from subscriber_mst where id=:id",nativeQuery = true)
	SubscriberMst getSubscriberById(int id);
	
	@Query(value="select*from subscriber_mst where user_name=:username",nativeQuery = true)
	SubscriberMst getSubscriberByUsername(String username);
	
	@Query(value="select count(password)  as passwordcount from subscriber_mst where password=:password and id!=:id",nativeQuery = true)
	Integer checkPassword(String password,int id);
	
	@Query(value="select count(*) as count from subscriber_mst join street_mst on street_mst.id=subscriber_mst.street_id join area_mst on area_mst.id=subscriber_mst.area_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join operator op on op.operator_id=subscriber_mst.operator_id left join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard where subscriber_mst.operator_id=:operatorid and subscriber_mst.area_id in :areaid",nativeQuery = true)
	Integer geSublcoAreaCount(int operatorid,List<Integer> areaid);
	
	@Query(value="select balance from subscriber_mst where id=:subid",nativeQuery = true)
	BigDecimal getSubscriberBalance(int subid);
	
	@Query(value="select area_id from subscriber_mst where id=:subid",nativeQuery = true)
	Integer getAreaidBySubid(int subid);
	
	@Query(value="select count(sal.id) count from smartcard_allocation sal,subscriber_accounts sa,cas_master cm where sa.castype=cm.id and sa.status=0 and sal.smartcard=sa.smartcard and sal.operator_id=:operatorid",nativeQuery = true)
	Integer getFirsttimeActivationCountByOpid(int operatorid);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getSubscriberListByOpid(List<Integer>opid);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getSubscriberListByOpidModel(List<Integer>opid,String model);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getSubscriberListByOpidModelCotton(List<Integer>opid,String model,List<Integer> carton);
	
	
	@Query(nativeQuery = true)
	List<DashboardMsoDTO>getDashboardAllInventroyReport();
	
	@Query(nativeQuery = true)
	List<DashboardMsoDTO>getDashboardReceptionInventroyReport();
	
	@Modifying
	@Transactional
	@Query(value = "update subscriber_mst set  is_lock=:islock  where operator_id=:operatorid", nativeQuery = true)
	int updatIslock(boolean islock, int operatorid);
	
	@Query(value = "select * from subscriber_mst where mobile_no=:mobileno", nativeQuery = true)
	SubscriberMst getSubscriberByMobileno(String mobileno);
	
	
	@Modifying
	@Transactional
	@Query(value = "update subscriber_mst set  hybrid_id=:hybridid  where id=:id", nativeQuery = true)
	int updatSubHybridid(Long hybridid, int id);
	
	@Query(value="select hybrid_id from subscriber_mst where id=:id",nativeQuery = true)
	Long getHybridIdBySubid(int id);
	
	@Query(value="select coalesce(count(sa.smartcard),0) as count from smartcard_allocation sa join cas_master cm on cm.id=sa.castype join subscriber_accounts sac on sac.smartcard=sa.smartcard join subscriber_mst as sm on sm.id=sac.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id where  sm.operator_id=:operatorid and sac.isblock_box=0",nativeQuery = true)
	Integer getTotalConnectionCount(int operatorid);
	
	
	@Query(value="select count(id) as count from subscriber_mst where reconnection_date is not null and id=:id",nativeQuery = true)
	Integer checkExpiryCount(int id);
	
	@Query(value="select reconnection_date from subscriber_mst where reconnection_date is not null and id=:subid",nativeQuery = true)
	String getExpiryDateBySubid(int subid);
	
	@Query(value="SELECT sm.mobile_no as mobileno,IF(ss.issuspend = 1, 'Suspend', 'Resumed') AS status, ca.cas_name as casname,sm.customer_name as customername,ss.smartcard,sa.boxid, ss.created_date AS createddate,IF(ss.updated_date IS NULL, 'NO_DATE', ss.updated_date) AS resumedate,pm.product_name as productname,coalesce(ss.remarks,'-') AS reason,IF(ss.extra2 IS NULL, 'NO DATE',ss.extra2) AS expirydate FROM  smartcard_suspend ss JOIN  subscriber_accounts sa ON sa.smartcard = ss.smartcard JOIN  subscriber_mst sm ON sa.sub_id = sm.id JOIN  package_master pm ON ss.package_id = pm.id JOIN cas_master ca ON ss.castype = ca.id WHERE date(ss.created_date) >=:fromdate AND date(ss.created_date) <=:todate AND sm.operator_id =:operatorid ORDER BY ss.created_date",nativeQuery = true)
	List<Map<String, Object>>getSuspendListByFromToDateOpid(int operatorid,String fromdate,String todate);
	
	@Query(value="select sm.customer_name,sm.address,sm.mobile_no,sa.smartcard from subscriber_accounts as sa,subscriber_mst as sm where date(sa.created_date) between  :fromdate and :todate and sm.operator_id =:operatorid and sm.id=sa.sub_id",nativeQuery = true)
	List<Map<String, Object>>getAllocatedSmartByFromToDateOpid(String fromdate,String todate,int operatorid);
	
	
	@Query(value="select sa.sub_id as id,sm.customer_name as customername,sm.mobile_no as mobileno,am.name as areaname,sm.address,sa.smartcard,sa.boxid,sa.activation_date as activationdate,sp.expiry_date as expirydate,pm.product_name as productname,cm.cas_name  as casname,'Suspended' as statusdisplay,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid,ss.created_date as createddate from smartcard_package as sp join package_master as pm on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type join area_mst am on am.id=sm.area_id join smartcard_suspend ss on ss.smartcard=sa.smartcard where sm.operator_id=:operatorid and sa.suspend_status=1 and sm.area_id in :areaid and sa.isblock_box=false and date(ss.created_date) between :fromdate and :todate",nativeQuery = true)
	List<Map<String, Object>>getSublcoSuspendListByFrTodate(List<Integer> areaid,int operatorid,String fromdate,String todate);
	
	@Query(value="select*from subscriber_mst where hybrid_id=:hybridid",nativeQuery = true)
	SubscriberMst getSubscriberByHybridid(Long hybridid);
	
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridRetailerid(int operatorid,int retailerid);
	
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdRetailerid(int operatorid,List<Integer> areaid,int retailerid);
	
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdRetailerid(int operatorid,List<Integer> areaid,int streetid,int retailerid);
	
	@Query(value="select coalesce((select count(*) as count from subscriber_mst where user_name=:username),0) as count",nativeQuery = true)
	Integer getCountByUsername(String username);
	
	@Query(nativeQuery = true)
	List<UserData>getSublcoSubList(List<Integer>areaid);
	
	@Query(value = "select count(id) as count from subscriber_mst where mobile_no=:mobile and id!=:id", nativeQuery = true)
	int getCountByMobileId(String mobile,int id);
	
	
	@Query(value="select count(*) as count from subscriber_mst where user_name=:username and id!=:id",nativeQuery = true)
	Integer getCountByUsernameId(String username,int id);
	
	@Query(value="select sl.smartcard,sm.customer_name from smartcard_allocation sl join subscriber_accounts sa on sa.smartcard=sl.smartcard join subscriber_mst sm on sm.id=sa.sub_id where sl.operator_id=:operatorid order by sm.customer_name asc",nativeQuery = true)
	List<Map<String, Object>>getSmartListByOpid(int operatorid);
	
	@Query(value="select sl.smartcard,sm.customer_name from smartcard_allocation sl join subscriber_accounts sa on sa.smartcard=sl.smartcard join subscriber_mst sm on sm.id=sa.sub_id where sl.operator_id=:operatorid and sl.castype=:castype order by sm.customer_name asc",nativeQuery = true)
	List<Map<String, Object>>getSmartListByOpidCastype(int operatorid,int castype);
	
	@Query(value="select sl.smartcard,sm.customer_name from smartcard_allocation sl join subscriber_accounts sa on sa.smartcard=sl.smartcard join subscriber_mst sm on sm.id=sa.sub_id where sl.operator_id=:operatorid and sl.castype=:castype and sa.status=:status order by sm.customer_name asc",nativeQuery = true)
	List<Map<String, Object>>getSmartListByOpidCastypeStatus(int operatorid,int castype,int status);
	
	@Query(value="select sl.smartcard,sm.customer_name from smartcard_allocation sl join subscriber_accounts sa on sa.smartcard=sl.smartcard join subscriber_mst sm on sm.id=sa.sub_id where sl.operator_id=:operatorid and sl.castype=:castype and sa.status=:status and sm.area_id in :arealist order by sm.customer_name asc",nativeQuery = true)
	List<Map<String, Object>>getSmartListByOpidCastypeStatusArea(int operatorid,int castype,int status,List<Integer>arealist);
	
	@Query(value="select sl.smartcard,sm.customer_name from smartcard_allocation sl join subscriber_accounts sa on sa.smartcard=sl.smartcard join subscriber_mst sm on sm.id=sa.sub_id where sl.operator_id=:operatorid  and sa.status=:status and sm.area_id in :arealist order by sm.customer_name asc",nativeQuery = true)
	List<Map<String, Object>>getSmartListByOpidStatusArea(int operatorid,int status,List<Integer>arealist);
	
	
	@Query(value="select sl.smartcard,sm.customer_name from smartcard_allocation sl join subscriber_accounts sa on sa.smartcard=sl.smartcard join subscriber_mst sm on sm.id=sa.sub_id where sl.operator_id=:operatorid  and sm.area_id in :arealist order by sm.customer_name asc",nativeQuery = true)
	List<Map<String, Object>>getSmartListByOpidArea(int operatorid,List<Integer>arealist);
	
	@Query(value="select sl.smartcard,sm.customer_name from smartcard_allocation sl join subscriber_accounts sa on sa.smartcard=sl.smartcard join subscriber_mst sm on sm.id=sa.sub_id where sl.operator_id=:operatorid and sl.castype=:castype  and sm.area_id in :arealist order by sm.customer_name asc",nativeQuery = true)
	List<Map<String, Object>>getSmartListByOpidCastypeArea(int operatorid,int castype,List<Integer>arealist);
	
	
	@Query(value="select sl.smartcard,sm.customer_name from smartcard_allocation sl join subscriber_accounts sa on sa.smartcard=sl.smartcard join subscriber_mst sm on sm.id=sa.sub_id where sl.operator_id=:operatorid  and sa.status=:status order by sm.customer_name asc",nativeQuery = true)
	List<Map<String, Object>>getSmartListByOpidStatus(int operatorid,int status);
	
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridRetaileridModel(int operatorid,int retailerid,String model);
	
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridRetaileridModelCartonbox(int operatorid,int retailerid,String model,List<String>carton);
	
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridModel(List<Integer> operatorid,String model);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridModelCartonbox(List<Integer> operatorid,String model,List<String>carton);
	
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdRetaileridModel(int operatorid,List<Integer> areaid,int retailerid,String model);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdRetaileridModelCarton(int operatorid,List<Integer> areaid,int retailerid,String model,List<String>carton);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdModel(List<Integer> operatorid,int areaid,String model);
	
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdModelCarton(List<Integer> operatorid,int areaid,String model,List<String>carton);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdRetaileridModel(int operatorid,List<Integer> areaid,int streetid,int retailerid,String model);
	
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdRetaileridModelCarton(int operatorid,List<Integer> areaid,int streetid,int retailerid,String model,List<String>carton);
	
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdModel(List<Integer> operatorid,int areaid,int streetid,String model);
	
	@Query(nativeQuery = true)
	List<LcoChangeDTO>getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdModelCarton(List<Integer> operatorid,int areaid,int streetid,String model,List<String>carton);
	
	@Query(value = "select coalesce(id,0) as id from subscriber_mst where hybrid_id=:hybridid", nativeQuery = true)
	Integer getSubIdByHybridid(Long hybridid);
	
	
	@Query(value="SELECT coalesce(COUNT(sp.smartcard),0) AS count FROM smartcard_package AS sp JOIN subscriber_accounts AS sa ON sp.smartcard = sa.smartcard JOIN subscriber_mst AS sm ON sa.sub_id = sm.id WHERE sa.status = 1 AND sm.operator_id in :operatorid AND DATE(sp.expiry_date) = date(date_add(now(),interval :days day)) AND sa.suspend_status = 0",nativeQuery = true)
	Integer getExpiryCountByDistributorToDay(List<Integer> operatorid,int days);
	
	
	@Query(value="select count(subscriber_accounts.smartcard) as count from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on  street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype where  subscriber_mst.is_delete=false  and subscriber_accounts.suspend_status=1 and subscriber_accounts.isblock_box=0  and subscriber_mst.operator_id in :operatorid order by subscriber_mst.customer_name",nativeQuery = true)
	Integer getSuspendCountByDistributor(List<Integer> operatorid);
	
	@Query(value="select coalesce(count(sa.smartcard),0) as count from subscriber_accounts as sa join subscriber_mst as sm on sm.id=sa.sub_id join cas_master cm on cm.id=sa.castype where  sm.operator_id in :operatorid and sa.isblock_box=0 and  sa.suspend_status=0 and  status=1",nativeQuery = true)
	Integer getActiveStatusCountDistributor(List<Integer> operatorid);
	
	@Query(value="select count(sa.smartcard) as count from subscriber_accounts as sa join subscriber_mst as sm on sm.id=sa.sub_id join cas_master cm  on cm.id=sa.castype where  sm.operator_id in :operatorid and sa.isblock_box= false and status=2",nativeQuery = true)
	Integer getDectiveStatusCountDistributor(List<Integer> operatorid);
	
	@Query(value="select count(subscriber_accounts.smartcard) as count from subscriber_mst join street_mst on street_mst.id=subscriber_mst.street_id join area_mst on area_mst.id=subscriber_mst.area_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id where subscriber_mst.operator_id in :operatorid and subscriber_accounts.isblock_box=false",nativeQuery = true)
	Integer getAreaCountByDistributor(List<Integer> operatorid);
	
	@Query(value="SELECT COUNT(id) AS count FROM subscriber_mst sm WHERE sm.operator_id in :operatorid AND NOT EXISTS (SELECT 1 FROM subscriber_accounts sa WHERE sa.sub_id = sm.id)",nativeQuery = true)
	Integer getNewSubscriberCountByDistributor(List<Integer> operatorid);
	
	
	@Query(value="select count(sal.id) count from smartcard_allocation sal,subscriber_accounts sa,cas_master cm where sa.castype=cm.id and sa.status=0 and sal.smartcard=sa.smartcard and sal.operator_id in :operatorid",nativeQuery = true)
	Integer getFirsttimeActivationCountByDistributor(List<Integer> operatorid);
	
	
	@Query(value="select coalesce(count(sa.smartcard),0) as count from smartcard_allocation sa join cas_master cm on cm.id=sa.castype join subscriber_accounts sac on sac.smartcard=sa.smartcard join subscriber_mst as sm on sm.id=sac.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id where  sm.operator_id in :operatorid and sac.isblock_box=0",nativeQuery = true)
	Integer getTotalConnectionCountByDistributor(List<Integer> operatorid);
	
	@Query(nativeQuery = true)
	MonthwiseLcoActivationCountDTO getAllLcowiseMonthwiseActiveCount(String fromdate,String todate,int operatorid,String month);
	
	
	@Query(nativeQuery = true)
	MonthwiseLcoActivationCountDTO getLcowiseMonthwiseActiveCount(String fromdate,String todate,int operatorid,String month);
	
	
//	@Query(value="select op.operator_id,op.operator_name,subscriber_mst.id as subid,subscriber_accounts.smartcard as smartcard,casform_id,customer_name,customer_name_l,father_name,date_of_birth,area_mst.name as area_name,street_mst.name as street_name,subscriber_mst.address,mobile_no,address_proof,email from subscriber_mst,street_mst,area_mst,subscriber_accounts,operator op where op.operator_id=subscriber_mst.operator_id and  subscriber_mst.operator_id in :opid  and area_mst.id=subscriber_mst.area_id and street_mst.id=subscriber_mst.street_id and subscriber_mst.id=subscriber_accounts.sub_id",nativeQuery = true)
//	List<Map<String, Object>>getSubscriberListByOpid(List<Integer>opid);
//	
	
//	@Query(value="select op.operator_id,op.operator_name,subscriber_mst.id as subid,subscriber_accounts.smartcard as smartcard,casform_id,customer_name,customer_name_l,father_name,date_of_birth,area_mst.name as area_name,street_mst.name as street_name,subscriber_mst.address,mobile_no,address_proof,email from subscriber_mst,street_mst,area_mst,subscriber_accounts,smartcard_allocation ssa,operator op where op.operator_id=subscriber_mst.operator_id and  subscriber_mst.operator_id in :opid  and area_mst.id=subscriber_mst.area_id and street_mst.id=subscriber_mst.street_id and subscriber_mst.id=subscriber_accounts.sub_id and ssa.smartcard=subscriber_accounts.smartcard and SUBSTRING(ssa.box_id,5,3) = :model",nativeQuery = true)
//	List<Map<String, Object>>getSubscriberListByOpidModel(List<Integer>opid,String model);
	
	
//	@Query(value="select op.operator_id,op.operator_name,subscriber_mst.id as subid,subscriber_accounts.smartcard as smartcard,casform_id,customer_name,customer_name_l,father_name,date_of_birth,area_mst.name as area_name,street_mst.name as street_name,subscriber_mst.address,mobile_no,address_proof,email from subscriber_mst,street_mst,area_mst,subscriber_accounts,smartcard_allocation ssa,operator op where op.operator_id=subscriber_mst.operator_id and  subscriber_mst.operator_id in :opid  and area_mst.id=subscriber_mst.area_id and street_mst.id=subscriber_mst.street_id and subscriber_mst.id=subscriber_accounts.sub_id and ssa.smartcard=subscriber_accounts.smartcard and SUBSTRING(ssa.box_id,5,3) = :model and ssa.cottonbox=:carton",nativeQuery = true)
//	List<Map<String, Object>>getSubscriberListByOpidModelCotton(List<Integer>opid,String model,int carton);
	
	
}
