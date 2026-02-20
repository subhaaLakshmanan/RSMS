package com.ridsys.rsms.repository;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AllServiceDTO;
import com.ridsys.rsms.DTO.AsonDateActiveOrDeactiveSubscriptionDTO;
import com.ridsys.rsms.DTO.PackageDate;
import com.ridsys.rsms.DTO.SmartcardPackageDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.DTO.SubscriberPackageDTO;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.smartcardRecharge;

import javax.persistence.Transient;
import javax.transaction.Transactional;

@Repository
public interface SmartcardPackageRepository extends JpaRepository<SmartcardPackage, BigInteger> {
	@Query(value = "select count(sp.id) as count from smartcard_package sp,cas_master cm where cm.id=sp.castype and cm.isactive=1 and find_in_set(sp.package_id,:packidlist) and sp.smartcard in(select smartcard from subscriber_accounts where status=1) and sp.expiry_date>=now()  order by sp.smartcard", nativeQuery = true)
	int getcountbyPackageid(String packidlist);

	@Query(value = "select count(*) as count from smartcard_package where package_id=:packageid and smartcard in(select smartcard from subscriber_accounts where status=1) and expiry_date>=now()  order by smartcard", nativeQuery = true)
	int getCountByPacakgeid(int packageid);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListReception(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListAll(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListByOperatorReception(String fromdate, String todate, int opid);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListByOperatorAll(String fromdate, String todate, int opid);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListReceptions(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListAlls(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListByOperatorReceptions(String fromdate, String todate, int opid);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListByOperatorAlls(String fromdate, String todate, int opid);

	@Query(value = "select package_id from smartcard_package where smartcard=:smartcard", nativeQuery = true)
	Integer getExistingPackageId(String smartcard);

	@Query(value = "select * from smartcard_package where smartcard=:smartcard and package_id=:packageid and isactive=true", nativeQuery = true)
	SmartcardPackage getexpiry_date_package(String smartcard, int packageid);

	@Query(value = "select*from smartcard_package where smartcard=:smartcard", nativeQuery = true)
	SmartcardPackage getBySmartcard(String smartcard);

	@Query(nativeQuery = true)
	int getExistingActivePackageId(String smartcard);

	SmartcardPackage findBySmartcard(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_package set updated_date = now(),package_id=:packageid,expiry_date =:expirydate ,is_recuring=:isrecurring where smartcard =:smartcard", nativeQuery = true)
	int update_smartcard_package(String smartcard, int packageid, String expirydate, boolean isrecurring);

	@Query(value = "SELECT DATEDIFF(:expirydate,:sldate) as days", nativeQuery = true)
	int getdifferentdays(String expirydate, String sldate);

	@Query(value = "select  pm.cas_product_id as cas_product_id,pm.id as package_id,am.smartcard as smartcard,am.expiry_date as expiry_date,al.log_date as updatedate from addonpackage_mst  as am join package_master pm on pm.id=am.package_id join (select log_date,addon_package_id from addonpackage_log where smartcard=:smartcard  and addon_package_id=:packageid order by id desc limit 1) as al on al.addon_package_id=am.package_id where  am.smartcard=:smartcard and am.package_id=:packageid and am.expiry_date>now() and type=:producttype and pm.id=am.package_id and pm.cas_type=:castype", nativeQuery = true)
	List<SmartcardPackage> getallAddonProduct_details(String smartcard, int packageid, int castype, int producttype);

	@Query(value = "select  pm.cas_product_id as channel_id, al.channel_id as chan_id,al.smartcard as smartcard,al.expiry_date as expiry_date,alc.log_date as updatedate from alacarte as al join package_master pm on pm.reference_id=al.channel_id join (select log_date,product_id from alacarte_log where smartcard=:smartcard  and product_id=:packageid order by id desc limit 1) as alc on alc.product_id=al.channel_id where al.smartcard=:smartcard and al.channel_id=:packageid and al.expiry_date>now() and al.channel_id=pm.reference_id and pm.cas_type=:castype and pm.type=:producttype", nativeQuery = true)
	List<SmartcardPackage> getallAlacarteProduct_details(String smartcard, int packageid, int castype, int producttype);

	@Query(value = "select pm.cas_product_id as  cas_product_id,if(sp.updated_date is null,sp.created_date,sp.updated_date) as updated_date,pm.id as package_id,pm.id as packid, sp.smartcard as smartcard,sp.expiry_date as expiry_date,pm.type as type   from smartcard_package  as sp join package_master pm on pm.id=sp.package_id where   sp.smartcard=:smartcard  and sp.expiry_date>now() and pm.type=:producttype and cas_type=:castype", nativeQuery = true)
	List<SmartcardPackage> getallBaseProduct_details(String smartcard, int castype, int producttype);

	@Query(value = "SELECT DATEDIFF(:expiry_date, :slab_date)", nativeQuery = true)
	int getDifferenceInDays(@Param("expiry_date") String expiryDate, @Param("slab_date") String slabDate);

	@Query(value = "SELECT COUNT(id) as count FROM smartcard_package sp WHERE sp.package_id =:packageId AND sp.smartcard =:smartcard", nativeQuery = true)
	Integer getCountSmartcardPackid(String smartcard, int packageId);

	@Modifying
	@Transactional
	@Query(value = "UPDATE smartcard_package sp SET sp.updated_date =now(), sp.package_id = :packageId,sp.expiry_date = :expiryDate, sp.transaction_id = :transactionId WHERE sp.smartcard = :smartcard", nativeQuery = true)
	Integer updateExpiryDateNew(@Param("smartcard") String smartcard, @Param("packageId") int packageId,
			@Param("expiryDate") String expiryDate, @Param("transactionId") String transactionId);

	@Query(value = "SELECT CASE WHEN COUNT(sp.id) > 0 THEN true ELSE false END FROM smartcard_package sp WHERE sp.package_id =:packageId AND sp.smartcard =:smartcard and expiry_date<=now()", nativeQuery = true)
	Integer getPackageExpired(String smartcard, int packageId);

	@Query(nativeQuery = true)
	List<SmartcardPackageDTO> getActiveProductList_OldRecord(String smartcard, int castype);

	@Query(value = "SELECT  COALESCE(updated_date, created_date) AS date FROM smartcard_package WHERE smartcard = :smartcard", nativeQuery = true)
	String getUpdatedDateBySmartcard(String smartcard);

	@Query(nativeQuery = true)
	PackageDate getSmartcardPackDate(String smartcard, String logdate);

	@Query(nativeQuery = true)
	PackageDate getSmartcardPackDates(String smartcard);

	@Query(value = "select count(id) as count from smartcard_package where smartcard=:smartcard", nativeQuery = true)
	int checkSmartcardCount(String smartcard);

	@Query(value = "select coalesce(transaction_id,0) as transaction_id from smartcard_package where smartcard=:smartcard", nativeQuery = true)
	String getTransactionIdBySmartcard(String smartcard);

	@Query(nativeQuery = true)
	List<SmartcardPackage> getallactivepackdetails(String smartcard);

	@Query(nativeQuery = true)
	List<SubscriberPackageDTO> getSubscriberCurrentPackageDetails(String smartcard);

	@Query(nativeQuery = true)
	List<SubscriberPackageDTO> getSubscriberCurrentAddonPackageDetails(String smartcard);

	@Query(nativeQuery = true)
	List<SubscriberPackageDTO> getSubscriberCurrentAlacartePackageDetails(String smartcard);

	@Query(nativeQuery = true)
	List<SmartcardPackage> getSmartcardListByOperatorIdActive(int operatorid);

	@Query(nativeQuery = true)
	List<SmartcardPackage> getSmartcardListByOperatorIdDeactive(int operatorid);

	@Query(nativeQuery = true)
	List<SmartcardPackage> getSmartcardListActive();

	@Query(nativeQuery = true)
	List<SmartcardPackage> getSmartcardListDeactive();

	@Modifying
	@Transactional
	@Query(value = "update smartcard_package set is_recuring =:isrecuring where smartcard =:smartcard", nativeQuery = true)
	Integer UpdateIsrecurringSmartcardPackage(String smartcard, boolean isrecuring);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatorid(String fromdate, String todate,
			int operatorid);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridAndOrderId(String fromdate, String todate,
			int operatorid, int orderid);

	@Query(nativeQuery = true)
	SmartcardPackage getSubscribtionBy7DaysReception(int days, int enddays, String date);

	@Query(nativeQuery = true)
	SmartcardPackage getSubscribtionBy7DaysAll(int days, int enddays, String date);

	@Query(value = "SELECT COUNT(sp.smartcard) AS count FROM smartcard_package AS sp JOIN subscriber_accounts AS sa ON sa.smartcard = sp.smartcard JOIN subscriber_mst AS sm ON sa.sub_id = sm.id  WHERE sp.expiry_date > NOW() AND sa.isblock_box = false AND sa.suspend_status = 0 AND sa.status = 1 AND find_in_set(sm.area_id,:areaid)", nativeQuery = true)
	Integer getCountActiveCountByAreaId(String areaid);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getReceptionAllOperatorActiveSubscriberReport(String date);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getReceptionOperatorActiveSubscriberReport(String date,
			int operatorid);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getReceptionAllOperatorDectiveSubscriberReport(String date);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getReceptionOperatorDectiveSubscriberReport(String date,
			int operatorid);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getAllOperatorActiveSubscriberReport(String date);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getOperatorActiveSubscriberReport(String date, int operatorid);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getAllOperatorDectiveSubscriberReport(String date);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getOperatorDectiveSubscriberReport(String date, int operatorid);

	@Query(nativeQuery = true)
	List<AllServiceDTO> getAllServiceReportByFromdateTodate(String fromdate, String todate);

	@Query(nativeQuery = true)
	List<AllServiceDTO> getAllServiceReportBySmartcardFromdateAndTodate(String smartcard, String fromdate,
			String todate);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getReceptionAllOperatorCasewiseActiveSubscriberReport(String date,
			int castype);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getReceptionAllOperatorCasewiseDeactiveSubscriberReport(String date,
			int castype);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getReceptionOperatorCasewiseActiveSubscriberReport(String date,
			int operatorid, int castype);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getReceptionOperatorCasewiseDeactiveSubscriberReport(String date,
			int operatorid, int castype);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getAllOperatorCasewiseActiveSubscriberReport(String date,
			int castype);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getAllOperatorCasewiseDectiveSubscriberReport(String date,
			int castype);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getOperatorCasewiseActiveSubscriberReport(String date, int operatorid,
			int castype);

	@Query(nativeQuery = true)
	List<AsonDateActiveOrDeactiveSubscriptionDTO> getOperatorCasewiseDeactiveSubscriberReport(String date,
			int operatorid, int castype);

	@Query(nativeQuery = true)
	List<SmartcardPackageDTO> getCurrentPackages(String productlist);

	@Query(value = "select distinct(SP.smartcard) as smartcard,if(new_addon!='0',1,0) as addon_count,if(new_alacarte!='0',1,0) as alacarte_count,CM.cas_name as casname,CM.id as castype,SM.customer_name,SA.boxid,SP.id,PM.product_name,SM.address,SM.mobile_no,SP.expiry_date,SP.package_id as package_id,PM.product_name,SA.boxid from smartcard_package as SP,package_master as PM,subscriber_accounts as SA,cas_master as CM,subscriber_mst as SM,smartcard_recharge as sr,smartcard_allocation sal where sal.smartcard=SA.smartcard  and SP.smartcard=SA.smartcard and SP.package_id=PM.id and SA.sub_id=SM.id and SA.status=1 and SM.operator_id=:operatorid and date(SP.expiry_date)>=:fromdate and  date(SP.expiry_date) <=:todate  and CM.id=SP.castype and sr.smartcard=SP.smartcard and SA.suspend_status=0 and SA.smartcard not in(select smartcard from bulk_operation where status=0 and product_type=1 group by smartcard)  and sr.id in(select max(id) from smartcard_recharge group by smartcard)  order by SP.expiry_date  limit 200", nativeQuery = true)
	List<Map<String, Object>> getBaseExpirySmartcardListByOpidFdateTdate(int operatorid, String fromdate,
			String todate);

	@Query(value = "select distinct(SP.smartcard) as smartcard,0 as addon_count,0 as alacarte_count,CM.cas_name as casname,CM.id as castype,SM.customer_name,SA.boxid,SP.id,PM.product_name,SM.address,SM.mobile_no,SP.expiry_date,SP.package_id as package_id,PM.product_name,SA.boxid from smartcard_package as SP,package_master as PM,subscriber_accounts as SA,cas_master as CM,subscriber_mst as SM,area_mst as am,smartcard_allocation sal where sal.smartcard=SA.smartcard  and SP.smartcard=SA.smartcard and SP.package_id=PM.id and SA.sub_id=SM.id and SA.status=1 and SM.operator_id=:operatorid and date(SP.expiry_date)>=:fromdate and  date(SP.expiry_date) <=:todate  and am.id=SM.area_id  and SM.area_id=:areaid  and CM.id=SP.castype and SA.suspend_status=0 and SA.smartcard not in(select smartcard from bulk_operation where status=0  and product_type=1 group by smartcard)  order by SP.expiry_date  limit 200", nativeQuery = true)
	List<Map<String, Object>> getBaseExpirySmartcardListByOpidFdateTdateAreaid(int operatorid, String fromdate,
			String todate, int areaid);

	@Query(value = "select distinct(SP.smartcard) as smartcard,0 as addon_count,0 as alacarte_count,CM.cas_name as casname,CM.id as castype,SM.customer_name,SA.boxid,SP.id,PM.product_name,SM.address,SM.mobile_no,SP.expiry_date,SP.package_id as package_id,PM.product_name,SA.boxid from smartcard_package as SP,package_master as PM,subscriber_accounts as SA,cas_master as CM,subscriber_mst as SM,smartcard_allocation sal,area_mst as am,street_mst as smt where sal.smartcard=SA.smartcard  and SP.smartcard=SA.smartcard and SP.package_id=PM.id and SA.sub_id=SM.id and SA.status=1 and SM.operator_id=:operatorid and date(SP.expiry_date)>=:fromdate and date(SP.expiry_date) <=:todate and am.id=SM.area_id and smt.id=SM.street_id and SM.street_id=:streetid and SM.area_id=:areaid and CM.id=SP.castype  and SA.suspend_status=0 and SA.smartcard not in(select smartcard from bulk_operation where status=0  and product_type=1 group by smartcard) order by SP.expiry_date  limit 200", nativeQuery = true)
	List<Map<String, Object>> getBaseExpirySmartcardListByOpidFdateTdateAreaidStreetid(int operatorid, String fromdate,
			String todate, int areaid, int streetid);

	@Query(value = "select distinct(SP.smartcard) as smartcard,if(new_addon!='0',1,0) as addon_count,if(new_alacarte!='0',1,0) as alacarte_count,CM.cas_name as casname,CM.id as castype,SM.customer_name,SA.boxid,SP.id,PM.product_name,SM.address,SM.mobile_no,SP.expiry_date,SP.package_id as package_id,PM.product_name,SA.boxid from smartcard_package as SP,package_master as PM,subscriber_accounts as SA,cas_master as CM,smartcard_recharge as sr,subscriber_mst as SM,packages as p,smartcard_allocation sal where sal.smartcard=SA.smartcard  and SP.smartcard=SA.smartcard and SP.package_id=PM.id and SA.sub_id=SM.id and SA.status=1 and SM.operator_id=:operatorid and date(SP.expiry_date)>=:fromdate and  date(SP.expiry_date) <=:todate  and CM.id=SP.castype and sr.smartcard=SP.smartcard and p.order_id=:orderid and p.order_id=PM.reference_id and PM.type=1 and SA.suspend_status=0 and SA.smartcard not in(select smartcard from bulk_operation where status=0 and product_type=1  group by smartcard) and sr.id in(select max(id) from smartcard_recharge group by smartcard) order by SP.expiry_date limit 200", nativeQuery = true)
	List<Map<String, Object>> getBaseExpirySmartcardListByOpidFdateTdateOrderid(int operatorid, String fromdate,
			String todate, int orderid);

	@Query(value = "select distinct(SP.smartcard) as smartcard,0 as addon_count,0 as alacarte_count,CM.cas_name as casname,CM.id as castype,SM.customer_name,SA.boxid,SP.id,PM.product_name,SM.address,SM.mobile_no,SP.expiry_date,SP.package_id as package_id,PM.product_name,SA.boxid from smartcard_package as SP,package_master as PM,subscriber_accounts as SA,cas_master as CM,subscriber_mst as SM,area_mst as am,packages as p,smartcard_allocation sal where sal.smartcard=SA.smartcard  and SP.smartcard=SA.smartcard and SP.package_id=PM.id and SA.sub_id=SM.id and SA.status=1 and SM.operator_id=:operatorid and date(SP.expiry_date)>=:fromdate and  date(SP.expiry_date) <=:todate  and CM.id=SP.castype and  p.order_id=:orderid and p.order_id=PM.reference_id and PM.type=1 and SA.suspend_status=0   and am.id=SM.area_id  and SM.area_id=:areaid  and SA.smartcard not in(select smartcard from bulk_operation where status=0 and product_type=1  group by smartcard) order by SP.expiry_date limit 200", nativeQuery = true)
	List<Map<String, Object>> getBaseExpirySmartcardListByOpidFdateTdateAreaidOrderid(int operatorid, String fromdate,
			String todate, int areaid, int orderid);

	@Query(value = "select distinct(SP.smartcard) as smartcard,0 as addon_count,0 as alacarte_count,CM.cas_name as casname,CM.id as castype,SM.customer_name,SA.boxid,SP.id,PM.product_name,SM.address,SM.mobile_no,SP.expiry_date,SP.package_id as package_id,PM.product_name,SA.boxid from smartcard_package as SP,package_master as PM,subscriber_accounts as SA,cas_master as CM,subscriber_mst as SM,area_mst as am,street_mst as smt,packages as p,smartcard_allocation sal where sal.smartcard=SA.smartcard  and SP.smartcard=SA.smartcard and SP.package_id=PM.id and SA.sub_id=SM.id and SA.status=1 and SM.operator_id=:operatorid and date(SP.expiry_date)>=:fromdate and  date(SP.expiry_date) <=:todate  and CM.id=SP.castype and p.order_id=:orderid and p.order_id=PM.reference_id and PM.type=1 and SA.suspend_status=0   and am.id=SM.area_id and smt.id=SM.street_id and SM.street_id=:streetid and SM.area_id=:areaid and SA.smartcard not in(select smartcard from bulk_operation where status=0 and product_type=1  group by smartcard) order by SP.expiry_date limit 200", nativeQuery = true)
	List<Map<String, Object>> getBaseExpirySmartcardListByOpidFdateTdateAreaidStreetidOrderid(int operatorid,
			String fromdate, String todate, int areaid, int streetid, int orderid);

	@Modifying
	@Transactional
	@Query(value = "update smartcard_package set smartcard =:newsmartcard,updated_date = now() where  smartcard =:smartcard", nativeQuery = true)
	int replace_smartcard(String smartcard, String newsmartcard);

	@Query(value = "select count(sp.smartcard)  as  count from smartcard_package as sp ,subscriber_accounts as sa,subscriber_mst as sm where sp.expiry_date>now() and sa.isblock_box=false and sa.suspend_status=0 and sa.status=1 and sa.sub_id=sm.id and sm.operator_id=:operatorid and sa.smartcard=sp.smartcard", nativeQuery = true)
	Integer getActiveSubscriptionByOpid(int operatorid);

	@Query(value = "select count(sp.smartcard)  as  count from smartcard_package as sp ,subscriber_accounts as sa,subscriber_mst as sm where sp.expiry_date<now() and  sa.isblock_box=false and sa.sub_id=sm.id and sm.operator_id=:operatorid and sa.smartcard=sp.smartcard and  sa.suspend_status=0 and sa.status=1", nativeQuery = true)
	Integer getDeactiveSubscriptionByOpid(int operatorid);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridSublco(String fromdate, String todate,
			int operatorid, List<Integer> arealist);

	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridAndOrderIdSublco(String fromdate,
			String todate, int operatorid, int orderid, List<Integer> arealist);

	@Query(value = "select package_id  from smartcard_package where smartcard=:smartcard and expiry_date>now()", nativeQuery = true)
	Integer getPackageidBySmartcard(String smartcard);

//	@Query(value = "SELECT   coalesce(pm.product_name,'-') as package_name, coalesce(pm.id,0) AS package_id, coalesce(pm.reference_id,0) as reference_id,coalesce((SELECT COUNT(sp.smartcard) FROM smartcard_package sp JOIN package_master pm2 ON sp.package_id = pm2.id JOIN subscriber_accounts sa ON sp.smartcard = sa.smartcard  JOIN subscriber_mst sm ON sa.sub_id = sm.id   WHERE pm2.reference_id = pm.reference_id  AND sm.operator_id = :operatorid AND sp.expiry_date > NOW() AND sa.suspend_status = 0 AND sa.status = 1 AND sa.isactive = 1),0) AS active_count,coalesce((SELECT COUNT(sp.smartcard) FROM smartcard_package sp JOIN package_master pm3 ON sp.package_id = pm3.id JOIN subscriber_accounts sa ON sp.smartcard = sa.smartcard   JOIN subscriber_mst sm ON sa.sub_id = sm.id  WHERE pm3.reference_id = pm.reference_id   AND sm.operator_id =:operatorid  AND sp.expiry_date < NOW() AND sa.suspend_status = 0 AND sa.status = 1 AND sa.isactive = 1),0) AS deactive_count,coalesce((select count(sa.smartcard) as count from subscriber_mst as sm join subscriber_accounts as sa on sa.sub_id=sm.id join operator as op on op.operator_id=sm.operator_id join cas_master cm on cm.id=sa.castype where sa.isblock_box=0 and op.operator_id=:operatorid),0) as totalcount FROM package_master pm JOIN packages p ON p.order_id = pm.reference_id WHERE pm.type = 1 AND pm.is_active = 1 AND pm.is_delete = 0 GROUP BY pm.reference_id ORDER BY p.disply_order", nativeQuery = true)
	@Query(value="SELECT   coalesce(pm.product_name,'-') as package_name, coalesce(pm.id,0) AS package_id, coalesce(pm.reference_id,0) as reference_id,0 as active_count,0 as deactive_count  FROM package_master pm JOIN packages p ON p.order_id = pm.reference_id WHERE pm.type = 1 AND pm.is_active = 1 AND pm.is_delete = 0 GROUP BY pm.reference_id ORDER BY p.disply_order",nativeQuery = true)
	List<Map<String, Object>> getAllBasePackageList();
	
	@Query(value="select coalesce((select count(sp.smartcard) from smartcard_package as sp, package_master as pm ,subscriber_accounts as sa, subscriber_mst as sm where sp.package_id=pm.id  and sp.smartcard=sa.smartcard and sa.sub_id=sm.id  and sm.operator_id=:operatorid and sp.expiry_date>now() and pm.reference_id=:referenceid and sa.suspend_status=0 and sa.status=1 and sa.isactive=1),0) as active_count,coalesce( (select count(sp.smartcard) from smartcard_package as sp, package_master as pm ,subscriber_accounts as sa, subscriber_mst as sm where sp.package_id=pm.id  and sp.smartcard=sa.smartcard and sa.sub_id=sm.id  and sm.operator_id=:operatorid and sp.expiry_date<now() and pm.reference_id=:referenceid and sa.suspend_status=0 and sa.status=1 and sa.isactive=1),0) as deactive_count",nativeQuery = true)
	Map<String, BigInteger> getActiveDeactiveCountByOpid(int operatorid,int referenceid);
	
	@Query(value="select coalesce(sm.photo,'-') as photo,coalesce(sa.smartcard,'-') as smartcard,coalesce(sa.sub_id,0) as sub_id,coalesce(sa.boxid,'-') as box_id,coalesce(sm.address,'-') as address,coalesce(sm.customer_name,'-') as customer_name,coalesce(pm.product_name,'-') as package_name,coalesce(sm.mobile_no,'-') as mobile_no,coalesce(sp.expiry_date,'-') as expiry_date,coalesce(cm.cas_name,'-')  as cas_name,coalesce(sa.is_recuring,0) as card_recuring,coalesce(sm.hybrid_id,0) as hybridid from smartcard_package as sp join package_master as pm  on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type where  sp.expiry_date>now() and sm.operator_id=:operatorid and pm.reference_id=:referenceid and pm.type=1 and sa.status=1 and sa.suspend_status=0 and sa.isactive=1 and sa.isblock_box=0 order by sm.customer_name",nativeQuery = true)
	List<Map<String, Object>>getActiveSubListByPackageIdOpid(int operatorid,int referenceid);
	
	@Query(value="select coalesce(sm.photo,'-') as photo,coalesce(sa.smartcard,'-') as smartcard,coalesce(sa.sub_id,0) as sub_id,coalesce(sa.boxid,'-') as box_id,coalesce(sm.address,'-') as address,coalesce(sm.customer_name,'-') as customer_name,coalesce(pm.product_name,'-') as package_name,coalesce(sm.mobile_no,'-') as mobile_no,coalesce(sp.expiry_date,'-') as expiry_date,coalesce(cm.cas_name,'-')  as cas_name,coalesce(sa.is_recuring,0) as card_recuring,coalesce(sm.hybrid_id,0) as hybridid from smartcard_package as sp join package_master as pm  on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type where  sp.expiry_date<now() and sm.operator_id=:operatorid and pm.reference_id=:referenceid and pm.type=1 and sa.status=1 and sa.suspend_status=0 and sa.isactive=1 and sa.isblock_box=0 order by sm.customer_name",nativeQuery = true)
	List<Map<String, Object>>getDeactiveSubListByPackageIdOpid(int operatorid,int referenceid);
	
	
//	@Query(value = "SELECT coalesce(pm.product_name,'-') AS package_name,coalesce(pm.id,0) AS package_id,coalesce(pm.reference_id,0) AS reference_id,coalesce((SELECT COUNT(sp1.smartcard) FROM smartcard_package sp1 JOIN package_master pm1 ON sp1.package_id = pm1.id JOIN subscriber_accounts sa1 ON sp1.smartcard = sa1.smartcard JOIN subscriber_mst sm1 ON sa1.sub_id = sm1.id  WHERE sm1.area_id IN :arealist AND sp1.expiry_date > NOW() AND sa1.suspend_status = 0 AND sa1.status = 1 AND pm1.reference_id = pm.reference_id),0) AS active_count,coalesce((SELECT COUNT(sp2.smartcard) FROM smartcard_package sp2 JOIN package_master pm2 ON sp2.package_id = pm2.id JOIN subscriber_accounts sa2 ON sp2.smartcard = sa2.smartcard JOIN subscriber_mst sm2 ON sa2.sub_id = sm2.id  WHERE sm2.area_id IN :arealist AND sp2.expiry_date < NOW() AND sa2.suspend_status = 0 AND sa2.status = 1 AND pm2.reference_id = pm.reference_id),0) AS deactive_count,coalesce((SELECT COUNT(sa3.smartcard) FROM smartcard_allocation sa3 JOIN retailer_master rm3 ON sa3.operator_id = rm3.operator_id  WHERE sa3.smartcard NOT IN (SELECT smartcard FROM subscriber_accounts) AND rm3.retailer_id = :retailerid),0) AS not_used_count,coalesce((SELECT COUNT(sa4.smartcard) FROM smartcard_allocation sa4 JOIN retailer_master rm4 ON sa4.operator_id = rm4.operator_id WHERE sa4.smartcard IN (SELECT smartcard FROM subscriber_accounts WHERE isblock_box = FALSE) AND rm4.retailer_id = :retailerid),0) AS totalcount FROM smartcard_package sp JOIN package_master pm ON sp.package_id = pm.id JOIN subscriber_accounts sa ON sp.smartcard = sa.smartcard JOIN subscriber_mst sm ON sa.sub_id = sm.id WHERE sm.area_id IN :arealist GROUP BY pm.reference_id", nativeQuery = true)
	@Query(value="select coalesce((select count(sp.smartcard) from smartcard_package as sp, package_master as pm ,subscriber_accounts as sa, subscriber_mst as sm where sp.package_id=pm.id  and sp.smartcard=sa.smartcard and sa.sub_id=sm.id   and sm.area_id in :arealist and sp.expiry_date>now() and pm.reference_id=:referenceid and sa.suspend_status=0 and sa.status=1),0) as active_count  , coalesce((select count(sp.smartcard) from smartcard_package as sp, package_master as pm ,subscriber_accounts as sa, subscriber_mst as sm where sp.package_id=pm.id  and sp.smartcard=sa.smartcard and sa.sub_id=sm.id  and sm.area_id in :arealist and sp.expiry_date<now() and pm.reference_id=:referenceid and sa.suspend_status=0 and sa.status=1),0) as deactive_count",nativeQuery = true)
	Map<String, BigInteger> getSublcoActiveDeactiveCountByOpidArea(List<Integer> arealist,int referenceid);

	
	@Query(value="select coalesce(sm.photo,'-') as photo,coalesce(sa.smartcard,'-') as smartcard,coalesce(sa.sub_id,0) as sub_id,coalesce(sa.boxid,'-') as box_id,coalesce(sm.address,'-') as address,coalesce(sm.customer_name,'-') as customer_name,coalesce(pm.product_name,'-') as package_name,coalesce(sm.mobile_no,'-') as mobile_no,coalesce(sp.expiry_date,'-') as expiry_date,coalesce(cm.cas_name,'-')  as cas_name,coalesce(sa.is_recuring,0) as card_recuring,coalesce(sm.hybrid_id,0) as hybridid from smartcard_package as sp join package_master as pm  on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type where  sp.expiry_date>now() and sm.area_id in :arealist and pm.reference_id=:referenceid and pm.type=1 and sa.status=1 and sa.suspend_status=0 and sa.isactive=1 and sa.isblock_box=0 order by sm.customer_name",nativeQuery = true)
	List<Map<String, Object>>getSublcoActiveSubListByPackageIdOpidArea(int referenceid,List<Integer>arealist);
	
	
	@Query(value="select coalesce(sm.photo,'-') as photo,coalesce(sa.smartcard,'-') as smartcard,coalesce(sa.sub_id,0) as sub_id,coalesce(sa.boxid,'-') as box_id,coalesce(sm.address,'-') as address,coalesce(sm.customer_name,'-') as customer_name,coalesce(pm.product_name,'-') as package_name,coalesce(sm.mobile_no,'-') as mobile_no,coalesce(sp.expiry_date,'-') as expiry_date,coalesce(cm.cas_name,'-')  as cas_name,coalesce(sa.is_recuring,0) as card_recuring,coalesce(sm.hybrid_id,0) as hybridid from smartcard_package as sp join package_master as pm  on pm.id=sp.package_id join subscriber_accounts as sa on sa.smartcard=sp.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join cas_master as cm on cm.id=pm.cas_type where  sp.expiry_date<now() and sm.area_id in :arealist and pm.reference_id=:referenceid and pm.type=1 and sa.status=1 and sa.suspend_status=0 and sa.isactive=1 and sa.isblock_box=0 order by sm.customer_name",nativeQuery = true)
	List<Map<String, Object>>getSublcoDeactiveSubListByPackageIdOpidArea(int referenceid,List<Integer>arealist);
	
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridArea(String fromdate, String todate,
			int operatorid,int areaid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridAreaStreet(String fromdate, String todate,
			int operatorid,int areaid,int streetid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridAndOrderIdArea(String fromdate, String todate,
			int operatorid, int orderid,int areaid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridAndOrderIdAreaStreetid(String fromdate, String todate,
			int operatorid, int orderid,int areaid,int streetid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridSublcoArea(String fromdate, String todate,
			int operatorid, int areaid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridSublcoAreaStreet(String fromdate, String todate,
			int operatorid, int areaid,int streetid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridAndOrderIdSublcoArea(String fromdate,
			String todate, int operatorid, int orderid, int areaid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberDetailsByDatePackOperatoridAndOrderIdSublcoAreaStreet(String fromdate,
			String todate, int operatorid, int orderid, int areaid,int streetid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListBySublcoAll(String fromdate, String todate,List<Integer>areaid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListBySublcoOpid(String fromdate, String todate,int areaid,int operatorid);
	
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListforSublcoAll(String fromdate, String todate,List<Integer>areaid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListforSublcoOpid(String fromdate, String todate,List<Integer>areaid,int operatorid);
	
	
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListBySublcoOpidArea(String fromdate, String todate,List<Integer> areaid,int operatorid);
	
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListforSublcoOpidAreaid(String fromdate, String todate,int areaid,int operatorid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListByOperatorArea(String fromdate, String todate, int opid,int areaid);
	
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListforOperatorArea(String fromdate, String todate,int areaid);
	
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListforByOperatorArea(String fromdate, String todate, int opid,int areaid);
	
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListByOperatorAreaStreet(String fromdate, String todate, int opid,int areaid,int streetid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListBySublcoOpidStreetid(String fromdate, String todate,int areaid,int operatorid,int streetid);
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListforByOperatorAreaStreet(String fromdate, String todate, int opid,int areaid,int streetid);
	
	
	@Query(nativeQuery = true)
	List<SubscriberDetails> getExpirySubscriberListforSublcoOpidAreaidStreet(String fromdate, String todate,int areaid,int operatorid,int streetid);
	
	
	@Query(value = "select count(sp.smartcard)  as  count from smartcard_package as sp ,subscriber_accounts as sa,subscriber_mst as sm where sp.expiry_date>now() and sa.isblock_box=false and sa.suspend_status=0 and sa.status=1 and sa.sub_id=sm.id and sm.operator_id in :operatorid and sa.smartcard=sp.smartcard", nativeQuery = true)
	Integer getActiveSubscriptionByDistributor(List<Integer> operatorid);
	
	@Query(value = "select count(sp.smartcard)  as  count from smartcard_package as sp ,subscriber_accounts as sa,subscriber_mst as sm where sp.expiry_date<now() and  sa.isblock_box=false and sa.sub_id=sm.id and sm.operator_id in :operatorid and sa.smartcard=sp.smartcard and  sa.suspend_status=0 and sa.status=1", nativeQuery = true)
	Integer getDeactiveSubscriptionByDistributor(List<Integer> operatorid);
	
}
