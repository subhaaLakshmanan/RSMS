package com.ridsys.rsms.repository;

import java.math.BigInteger;
import java.util.List;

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

	@Query(value = "select pm.cas_product_id as  cas_product_id,if(sp.updated_date is null,sp.created_date,sp.updated_date) as updated_date,pm.id as package_id,pm.id as packid, sp.smartcard as smartcard,sp.expiry_date as expiry_date   from smartcard_package  as sp join package_master pm on pm.id=sp.package_id where   sp.smartcard=:smartcard  and sp.expiry_date>now() and pm.type=:producttype and cas_type=:castype", nativeQuery = true)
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
	List<SmartcardPackageDTO> getCurrentPackages(String productlist);
}
