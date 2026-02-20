package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.commons.compress.harmony.pack200.PackingOptions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AsonDateProductwiseSubscriptionDTO;
import com.ridsys.rsms.DTO.DashboardChannelDTO;
import com.ridsys.rsms.DTO.DashboardPackageDTO;
import com.ridsys.rsms.DTO.OverallReportDTO;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.WeeklySubscriptionDTO;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.service.AddonAlacarteCountDetails;

import javax.transaction.Transactional;

@Repository
public interface PackageMasterRepository extends JpaRepository<PackageMaster, Integer> {
	@Query(value = "select count(*) as count from package_master where cas_product_id=:productid and cas_type=:castype and type=:type", nativeQuery = true)
	int getcountbyProductCasAndType(int productid, int castype, int type);

	@Query(value = "select count(*) as count from package_master where cas_product_id=:productid and cas_type=:castype", nativeQuery = true)
	int getcountbyProductCas(int productid, int castype);

	@Query(value = "select * from package_master where reference_id=:referenceid and cas_type=:castype and type=:type", nativeQuery = true)
	int getcountbyReferenceCasAndType(int referenceid, int castype, int type);

	@Query(value = "select coalesce((select count(*) as count from package_master where (reference_id=:referenceid or cas_product_id=:referenceid) and type=:type),0) as count", nativeQuery = true)
	int getcountbyReferenceAndType(int referenceid, int type);

	@Query(value = "select*from package_master order by id desc limit 1", nativeQuery = true)
	PackageMaster getlastid();

	@Query(value = "select count(*) as count from package_master where (reference_id=:referenceid or cas_product_id=:casproductid) and type=:type and reference_id!=:referenceid", nativeQuery = true)
	int getcountbyCasproductTypeRefercenId(int casproductid, int type, int referenceid);

	@Query(value = "select count(*) as count from package_master where cas_product_id=:casproductid and type=:type and reference_id!=:referenceid and cas_type=:castype", nativeQuery = true)
	int getcountbyCasproductTypeRefercenIdCastype(int casproductid, int type, int referenceid, int castype);

	@Query(value = "select*from package_master where reference_id=:referenceid and type=:type", nativeQuery = true)
	List<PackageMaster> findallbyReferenceIdAndType(int referenceid, int type);

	@Query(value = "select * from package_master where reference_id=:referenceid and cas_type=:castype and type=:type", nativeQuery = true)
	PackageMaster getbyReferenceCasAndType(int referenceid, int castype, int type);

	@Modifying
	@Transactional
	@Query(value = "update package_master set rate=:rate,updated_date=:date,cas_product_id=:productid,product_name=:packagename,tax=:tax,lco_commission=:lcocommission,customer_amount=:customeramount,mso_amount=:msoamount where reference_id=:referenceid and cas_type=:castype and type=:type", nativeQuery = true)
	int updatepackagedata(double rate, String date, int productid, String packagename, double tax, double lcocommission,
			double customeramount, double msoamount, int referenceid, int castype, int type);

	@Query(value = "select count(*) as count from package_master where reference_id=:referenceid and type=:type", nativeQuery = true)
	int getcountbyReferenceType(int referenceid, int type);

	@Query(value = "select*from package_master where type=:type", nativeQuery = true)
	List<PackageMaster> getpackagemasterdetailsbyType(int type);

	@Query(value = "select*from package_master where type=:type and cas_type=:castype", nativeQuery = true)
	List<PackageMaster> getpackagemasterdetailsbyTypeCastype(int type, int castype);

	@Query(value = "select count(*) as count from package_master where (reference_id=:referenceid or cas_product_id=:referenceid) and type=:type and reference_id!=:referenceid", nativeQuery = true)
	int getcountbyNotInReferenceAndType(int referenceid, int type);

	@Query(value = "select group_concat(id) as pidlist from package_master where reference_id=:referenceid and type=:type", nativeQuery = true)
	String getPackidListByIdType(int referenceid, int type);

	@Query(value = "select group_concat(cas_product_id) as list from package_master where find_in_set(reference_id,:chanlist) and cas_type=:castype and type=:type", nativeQuery = true)
	String getListByPackCasType(String chanlist, int type, int castype);

	@Query(nativeQuery = true)
	List<PackageInformation> getListByCastype(String allchanlist, int castype, int type);

	@Modifying
	@Transactional
	@Query(value = "update package_master set is_delete=:status,updated_date=now() where id=:id", nativeQuery = true)
	void updatepackage(int id, boolean status);

	@Query(value = "select*from package_master where type=:type and reference_id=:referenceid and is_delete=false", nativeQuery = true)
	List<PackageMaster> getpackagemasterdetailsbyTypereferenceId(int type, int referenceid);

	@Query(value = "select id from package_master order by id desc limit 1", nativeQuery = true)
	int getPMlastid();

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getCardActiveProductIdListOldRecord(String smartcard, int castype);

	@Query(value = "select cas_product_id as casproductid from package_master where id=:packageid and cas_type=:castype", nativeQuery = true)
	Integer getcasproductid(int packageid, int castype);

	@Query(value = "select if(pk.channel_list is null,'0',pk.channel_list) as channellist from packages pk join package_master pm on pm.reference_id=pk.order_id join smartcard_package sp on sp.package_id=pm.id where sp.smartcard=:smartcard", nativeQuery = true)
	String getChannellist(String smartcard);

	@Query(value = "SELECT COALESCE(CASE WHEN RIGHT(all_channel_lists, 1) = ',' THEN SUBSTRING(all_channel_lists, 1, LENGTH(all_channel_lists) - 1) ELSE all_channel_lists END,  '0') AS channellist FROM (SELECT GROUP_CONCAT(COALESCE(CASE WHEN RIGHT(channel_list, 1) = ',' THEN SUBSTRING(channel_list, 1, LENGTH(channel_list) - 1) ELSE channel_list END)  SEPARATOR ',') AS all_channel_lists FROM (SELECT COALESCE(CASE WHEN RIGHT(pk.channel_list, 1) = ',' THEN SUBSTRING(pk.channel_list, 1, LENGTH(pk.channel_list) - 1) ELSE  pk.channel_list END) AS channel_list FROM packages pk JOIN package_master pm ON pm.reference_id = pk.order_id JOIN smartcard_package sp ON sp.package_id = pm.id WHERE sp.smartcard = :smartcard AND pm.type = 1 UNION ALL SELECT COALESCE(CASE WHEN RIGHT(ak.addon_channel_list, 1) = ',' THEN SUBSTRING(ak.addon_channel_list, 1, LENGTH(ak.addon_channel_list) - 1) ELSE ak.addon_channel_list END) AS channel_list FROM  addonpackage ak JOIN package_master pm ON pm.reference_id = ak.order_id JOIN addonpackage_mst am ON am.package_id = ak.id WHERE am.smartcard = :smartcard AND am.expiry_date > NOW() AND am.is_active = TRUE AND pm.type = 2 UNION ALL    SELECT  COALESCE( CASE  WHEN RIGHT(GROUP_CONCAT(c.channel_id), 1) = ',' THEN  SUBSTRING(GROUP_CONCAT(c.channel_id), 1, LENGTH(GROUP_CONCAT(c.channel_id)) - 1) ELSE                    GROUP_CONCAT(c.channel_id) END) AS channel_list FROM  alacarte a  JOIN  channel c ON c.channel_id = a.channel_id  WHERE a.smartcard = :smartcard AND a.expiry_date > NOW()) AS combined_channel_lists) AS final_combined_list", nativeQuery = true)
	String getallChannellist(String smartcard);

	@Query(nativeQuery = true)
	List<PackageInformation> getCurrentPackages(String productlist);

	@Query(value = "select pm.id as id from package_master as pm , addonpackage_mst as am  where am.smartcard=:smartcard and am.package_id=pm.id and am.is_active=true and am.expiry_date>now()", nativeQuery = true)
	List<Integer> getallAddonPackages_id(String smartcard);

	@Query(value = "select *,round(rate+tax,2) as customeramount,round((rate+tax)-lco_commission,2) as lcoamount from package_master where id=:id", nativeQuery = true)
	PackageMaster getById(int id);

	@Query(value = "select * from package_master where reference_id=:referenceid and cas_type=:castype and type=:type", nativeQuery = true)
	PackageMaster getByReferenceIdCastype(int referenceid, int castype, int type);

	@Query(value = "select  cas_product_id from package_master where cas_type=:castype and find_in_set(reference_id,:channelid) and type=:type  and is_delete=0", nativeQuery = true)
	List<Integer> getCasproductidlist(String channelid, int castype, int type);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getBaseSubscriptionDetails();

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getBaseSubscriptionDetailsReception();

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAddonSubscriptionDetails();

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAddonSubscriptionDetailsReception();

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAlacarteSubscriptionDetails();

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAlacarteSubscriptionDetailsReception();

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getBaseProductReferenceDetails(int castype);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAddonProductReferenceDetails(int castype);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAlacarteProductReferenceDetails(int castype);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getallPackageListByType(int type);

	@Query(value = "select round((sum(customer_amount/30))*:days,2) as customer_amount from package_master  where find_in_set(id,:packageid)", nativeQuery = true)
	double perDayCustomerAmountByDays(String packageid, int days);

	@Query(value = "SELECT coalesce((SUM(customer_amount / 30)),0) as customeramount FROM package_master WHERE find_in_set(id,:channellist)", nativeQuery = true)
	Double findSumCustomerAmount(@Param("channellist") String channellist);

	@Query(value = "SELECT round(sum(customer_amount),2) as customeramount FROM package_master WHERE find_in_set(id,:packageid)", nativeQuery = true)
	Double getCustomerAmount(String packageid);

	@Query(value = "SELECT COUNT(lcm.id) AS count FROM package_master pm INNER JOIN lco_commission_master lcm   ON pm.type = lcm.product_type AND pm.reference_id = lcm.product_id WHERE lcm.isDistributor = 0 AND lcm.lco_group_id = :lcogroupid AND pm.id = :packid", nativeQuery = true)
	Integer checkPackUnderLcoGroup(int lcogroupid, int packid);

//	@Query(value = "SELECT COUNT(lcm.id) AS count FROM package_master pm INNER JOIN lco_commission_master lcm   ON pm.type = lcm.product_type AND pm.reference_id = lcm.product_id WHERE lcm.isDistributor = :isdistributor AND lcm.lco_group_id = :lcogroupid AND pm.id = :packid", nativeQuery = true)
//	Integer checkPackUnderDistributor(int lcogroupid, int packid,boolean isdistributor);

	@Query(value = "select if(lcm.is_percentage=0,(pm.customer_amount-lcm.commission_value)/30,(pm.customer_amount-(pm.customer_amount/100*lcm.commission_value))/30)  as msoamount from package_master pm, lco_commission_master lcm  where  pm.type=lcm.product_type and pm.reference_id=lcm.product_id and lcm.lco_group_id=:lcogroupid and pm.id=:packid and lcm.isDistributor=false", nativeQuery = true)
	double getTotalMsoAmountUnderLcoGroup(int packid, int lcogroupid);

	@Query(value = "select (mso_amount/30) as msoamount from package_master WHERE id = :id", nativeQuery = true)
	double getTotalMsoAmountComm(int id);

	int findReferenceIdById(int id);

	double findLcoCommissionById(int id);

	@Query(value = "SELECT coalesce(ROUND((SUM(IF(lc.is_percentage=0, ROUND((pm.customer_amount-lc.commission_value),2),ROUND((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) /30)) * :days, 2),0) AS msoamount FROM package_master AS pm JOIN lco_commission_master AS lc ON pm.reference_id = lc.product_id WHERE  lc.isDistributor=0  and lc.product_id>0 and pm.id = :pmId AND lc.lco_group_id = :lcoGroupId AND lc.isactive = 1 AND pm.is_delete = 0", nativeQuery = true)
	Double findMsoAmountForLcoGroup(int pmId, int lcoGroupId, int days);

	@Query(value = "select coalesce((SELECT coalesce(ROUND((pm.mso_amount / 30) * :days, 2),0) AS mso_amount FROM package_master pm WHERE pm.id = :pmId),0) as mso_amount", nativeQuery = true)
	Double findMsoAmount(int pmId, int days);

	@Query(value = "SELECT (IF(lc.is_percentage = 0, ROUND((pm.customer_amount-lc.commission_value),2),ROUND((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) / 30) * :days + ((sr.sublco_rate / 30) * :days) AS msoamount FROM sublco_rate sr JOIN package_master pm ON pm.reference_id = sr.package_id JOIN packages p ON p.package_id = sr.package_id JOIN lco_commission_master lc ON pm.reference_id = lc.product_id WHERE lc.isDistributor=0 and lc.product_id>0 and sr.operator_id = :opId AND sr.retailer_id = :retailerId AND sr.package_id = :packageId AND lc.lco_group_id = :lcoGroupId AND lc.isactive = 1 AND pm.is_delete = 0 GROUP BY p.package_id", nativeQuery = true)
	Double findSublcoRate(int opId, int retailerId, int packageId, int days, int lcoGroupId);

	@Query(value = "select coalesce(sum(rate/30),0) as customeramount from package_master  where id IN (:channellist)", nativeQuery = true)
	double getCustomerPerDayRate(@Param("channellist") String channellist);

	@Query(value = "select coalesce(sum(tax/30),0) as customeramount from package_master  where id IN (:channellist)", nativeQuery = true)
	double getCustomerPerDayTax(String channellist);

	PackageMaster findById(int id);

	@Query(value = "select * from package_master  where id=:id and cas_type=:castype", nativeQuery = true)
	PackageMaster getBycas(int id, int castype);

//	@Query(name = "PackageInfo.getPerDayAmountUnderLcoGroup", nativeQuery = true)
//	List<PackageInformation> getPerDayAmountUnderLcoGroup(int packid, int lcogroupid);
//
//	@Query(value = "select id,type,product_name as productname,cas_product_id as casproductid,(mso_amount/30) as msoamount,(lco_commission/30) as lcocommission,(rate/30) as rate,(customer_amount/30) as customeramount,(tax/30) as tax,reference_id as referenceid from package_master  where id=:packid", nativeQuery = true)
//	List<PackageInformation> getPerDayAmount(int packid);
//	
	@Query(nativeQuery = true)
	PackageInformation getPerDayAmount(int packid);

	@Query(nativeQuery = true)
	PackageInformation getPerDayAmountUnderLcoGroup(int packid, int lcogroupid, int days);

	@Modifying
	@Transactional
	@Query(value = "update package_master set rate = :rate,updated_date = now(),cas_product_id=:casproductid,product_name=:productname,tax=:tax,lco_commission=:lcocommission,customer_amount=:customeramount,mso_amount=:msoamount where reference_id=:referenceid and cas_type=:castype  and type=:type", nativeQuery = true)
	int updateCasProduct_Rate(double rate, int casproductid, String productname, double tax, double lcocommission,
			double customeramount, double msoamount, int referenceid, int castype, int type);

	@Modifying
	@Transactional
	@Query(value = "update package_master set rate = :rate,updated_date = now(),cas_product_id=:casproductid,product_name=:productname,tax=:tax,lco_commission=:lcocommission,customer_amount=:customeramount,mso_amount=:msoamount where reference_id=:referenceid  and type=:type", nativeQuery = true)
	int updatePackageRate(double rate, int casproductid, String productname, double tax, double lcocommission,
			double customeramount, double msoamount, int referenceid, int type);

	@Modifying
	@Transactional
	@Query(value = "update package_master set rate = :rate,updated_date = now(),cas_product_id=:casproductid,product_name=:productname,tax=:tax,lco_commission=:lcocommission,customer_amount=:customeramount,mso_amount=:msoamount,reference_id=:refid where reference_id=:referenceid and cas_type=:castype  and type=:type", nativeQuery = true)
	int updateCasProductRate(double rate, int casproductid, String productname, double tax, double lcocommission,
			double customeramount, double msoamount, int referenceid, int castype, int type, int refid);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> findByProductSubscriptionDetails(String productlist, int days);

	@Query(nativeQuery = true)
	List<PackageInformation> getPackageInfo(String productlist, int castype);

	@Query(value = "SELECT id from( select 1 AS type, IF(GROUP_CONCAT(package_id SEPARATOR ',') IS NULL, 0, GROUP_CONCAT(package_id SEPARATOR ',')) AS id FROM packages WHERE operator_list NOT LIKE :operatorid UNION ALL SELECT 2 AS type, IF(GROUP_CONCAT(id SEPARATOR ',') IS NULL, 0, GROUP_CONCAT(id SEPARATOR ',')) AS id  FROM addonpackage  WHERE operator_list NOT LIKE :operatorid UNION ALL SELECT 3 AS type, IF(GROUP_CONCAT(channel_id SEPARATOR ',') IS NULL, 0, GROUP_CONCAT(channel_id SEPARATOR ',')) AS id FROM channel WHERE operator_list NOT LIKE :operatorid) as productlist where type=:type", nativeQuery = true)

//	@Query(value = "select coalesce((SELECT id FROM (SELECT  1 AS type,COALESCE(GROUP_CONCAT(package_id), '0') AS id  FROM packages  WHERE FIND_IN_SET(:operatorid, operator_list) = 0  UNION ALL  SELECT  2 AS type,COALESCE(GROUP_CONCAT(id), '0') AS id FROM addonpackage WHERE FIND_IN_SET(:operatorid, operator_list) = 0 UNION ALL SELECT 3 AS type,COALESCE(GROUP_CONCAT(channel_id), '0') AS id  FROM channel  WHERE FIND_IN_SET(:operatorid, operator_list) = 0) AS productlist WHERE type = 2),0) as productlist", nativeQuery = true)
	String getallBaseChannelsByOperatoridType(@Param("operatorid") int operatorid,@Param("type") int type);

	@Query(nativeQuery = true)
	List<PackageMaster> getAllBaseByCastypeTypeAndProductList(int castype, int type, String productlist);

	@Query(nativeQuery = true)
	List<PackageMaster> getAllAddonByCastypeTypeAndProductList(int castype, int type, String productlist);

	@Query(nativeQuery = true)
	List<PackageMaster> getAllChanByCastypeTypeAndProductList(int castype, int type, String productlist);

	@Query(nativeQuery = true)
	List<SmartcardPackage> getAllProductDetails(String smartcard, int castype);

	@Query(value = "select id from package_master where cas_type=:castype and type=:type and cas_product_id=:casproductid", nativeQuery = true)
	int getIdByCastypeCasproductIdAndType(int castype, int type, int casproductid);

	@Query(value = "select coalesce((select coalesce(id,0) as id from package_master  where find_in_set(id,:channellist) and type=:type),0) as id", nativeQuery = true)
	Integer getBasedIdBychannelist(String channellist, int type);

	@Query(value = "select reference_id from package_master where type=:type and id=:id", nativeQuery = true)
	Integer getReferenceIdById(int id, int type);

	@Query(value = "select coalesce(round((sum(customer_amount/30))*:days,2),0) as customer_amount from package_master where find_in_set(id,:channellist)  and type in (2,3)", nativeQuery = true)
	double getPerDayCustomerAmountWithoutBase(String channellist, int days);

	@Query(value = "select coalesce(round((sum(mso_amount/30))*:days,2),0) as mso_amount from package_master where find_in_set(id,:channellist)  and type in (2,3)", nativeQuery = true)
	double getPerDatMsoamountWithoutBase(String channellist, int days);

//	@Query(value="SELECT ROUND((SUM(IF(lc.is_percentage = 0,ROUND(pm.customer_amount - lc.commission_value, 2),ROUND(pm.customer_amount - (pm.rate / 100 * lc.commission_value), 2)) / 30) * :days), 2) AS mso_amount FROM package_master AS pm JOIN lco_commission_master AS lc ON pm.reference_id = lc.product_id AND pm.type = lc.product_type WHERE lc.product_id > 0 AND lc.isactive = 1 AND lc.lco_group_id = :lcogroupid AND pm.is_delete = 0 AND pm.id = :packageid",nativeQuery = true)
//	double getMsoAmountByUnderThisPackLcoGroup(int days,int packageid,int lcogroupid);

	@Query(value = "SELECT coalesce((IF(lc.is_percentage = 0, ROUND(pm.customer_amount - lc.commission_value, 2), ROUND(pm.customer_amount - (pm.rate / 100 * lc.commission_value), 2) ) / 30 * :days) + ((sr.sublco_rate / 30) * :days),0) AS mso_amount FROM sublco_rate AS sr  JOIN packages AS p ON p.package_id = sr.package_id JOIN package_master AS pm ON p.order_id = pm.reference_id JOIN  lco_commission_master AS lc ON pm.reference_id = lc.product_id AND pm.type = lc.product_type WHERE  lc.product_id > 0 AND lc.isactive = 1 AND lc.lco_group_id = :lcogroupid AND pm.is_delete = 0 AND sr.operator_id = :operatorid AND sr.retailer_id = :retailerid AND sr.package_id = :packageid GROUP BY p.package_id", nativeQuery = true)
	double getMsoAmountNotInLcoGroup(int days, int lcogroupid, int operatorid, int packageid, int retailerid);

	@Query(nativeQuery = true)
	PackageInformation getBaseAddonAlacart(String channellist);

	@Query(nativeQuery = true)
	List<PackageInformation> getPackInfoRefund(String productlist);

	@Query(nativeQuery = true)
	List<PackageInformation> getPackInfoRefund1(List<Integer> productlist);

//	@Query(nativeQuery = true)
//	List<PackageInformation> getPerDayAmountRefund(@Param("idList") List<Integer> idList);getPackInfoByLcogrouidPackidOpIdRetailerIdAndDays

	@Query(nativeQuery = true)
	List<PackageInformation> getPerDayAmountRefund(String idList);

	@Query(nativeQuery = true)
	List<PackageInformation> getPerDayAmountRefund1(List<Integer> idList);

	@Query(nativeQuery = true)
	List<PackageInformation> CancelCalculationForAll(String productlist, int days);

	@Query(nativeQuery = true)
	List<PackageInformation> CancelCalculationFcas(String productlist, int days);

	@Query(nativeQuery = true)
	List<PackageInformation> RemoveProdIdList(String smartcard, int days, String productlist);

	@Query(nativeQuery = true)
	List<PackageInformation> RemoveProdIdList1(String smartcard, int days, List<Integer> productlist);

	@Query(value = "SELECT GROUP_CONCAT(product_name, -(customer_amount)) AS list FROM package_master WHERE find_in_set(id,:productlist)", nativeQuery = true)
	String getPackageNameByProductlist(String productlist);

	@Query(value = "SELECT  COALESCE(GROUP_CONCAT(pm.id), '0') AS productlist FROM lco_commission_master lcm JOIN  package_master pm ON lcm.product_id = pm.reference_id AND lcm.product_type = pm.type WHERE  lcm.lco_group_id = :lcogroupid  AND pm.cas_type = :castype", nativeQuery = true)
	String getPackIdByLcogroupIdAndCastype(int lcogroupid, int castype);

	@Query(value = "select coalesce(group_concat(id),0) as plist from package_master where find_in_set(id,:channellist) and type!=:type", nativeQuery = true)
	String getPackIdWithoutAlacarte(String channellist, int type);

	@Query(value = "select * from package_master  where find_in_set(id,:channellist) and type=:type", nativeQuery = true)
	PackageMaster getBasedBychannelistType(String channellist, int type);

	@Query(value = "select coalesce((select coalesce( if(lcm.is_percentage,((pm.customer_amount/100)*lcm.commission_value)/30,lcm.commission_value/30),0) as lcocommission from package_master pm join lco_commission_master lcm on pm.type=lcm.product_type and pm.reference_id=lcm.product_id where lcm.lco_group_id=:lcogroupid and pm.id=:packageid and lcm.isDistributor=0),0) as lcocommission", nativeQuery = true)
	double getLcoCommissionUnderLcoGroup(int packageid, int lcogroupid);

	@Query(value = "select (lco_commission/30) as lco_commission from package_master where id=:pacakgeid", nativeQuery = true)
	double getTotalLcoCommissionByPackageid(int pacakgeid);

	@Query(nativeQuery = true)
	List<PackageMaster> getallAddonPackageUI(int castype, String smartcard, int baseid, String productlist,
			int packagetype, int producttype);

	@Query(nativeQuery = true)
	List<PackageInformation> findWhenChecked(String channelList, int lcoGroupId);

	@Query(nativeQuery = true)
	List<PackageInformation> findWhenNotChecked(String channelList);

	@Query(nativeQuery = true)
	List<PackageInformation> findWhenSublcoRateExists(String channelList, int retailerid, int days);

	@Query(value = "select coalesce(group_concat(product_name),'0') as productname from package_master where find_in_set(id,:list)", nativeQuery = true)
	String packagenameList(String list);

	@Query(value = "select cas_product_id as casproductid from package_master where find_in_set(id,:packageid) and cas_type=:castype and is_delete=0", nativeQuery = true)
	List<Integer> getCasProductList(String packageid, int castype);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAddondetailsBySmartcard(String smartcard);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAlacartedetailsBySmartcard(String smartcard);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAddonlistByCastype(int castype);

	@Query(value = "SELECT coalesce(GROUP_CONCAT(pm.id),'0') AS id FROM package_master pm JOIN addonpackage ap ON pm.reference_id = ap.order_id JOIN broadcaster_master bm ON ap.broadcaster_id = bm.id WHERE pm.type = 2 AND pm.cas_type = :castype AND pm.is_active = TRUE AND pm.is_delete = 0 AND pm.id NOT IN (SELECT package_id FROM addonpackage_mst WHERE smartcard = :smartcard AND expiry_date > NOW()) AND ap.id NOT IN (SELECT cp.reference_id  FROM packages p JOIN package_master pm ON p.order_id = pm.reference_id JOIN combo_packages cp ON cp.package_id = p.package_id WHERE find_in_set(pm.id,:existinglist)  AND cp.package_type = 1 AND cp.product_type = 1) AND find_in_set(pm.id,:addonlist) ORDER BY pm.product_name", nativeQuery = true)
	String getAllAddonPackageBulk(String smartcard, String existinglist, String addonlist, int castype);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAlacartelistByCastype(int castype);

	@Query(value = "select reference_id from package_master where find_in_set(id,:packageid)", nativeQuery = true)
	List<String> getReferenceIdByPackageid(String packageid);

	@Query(value = "SELECT COUNT(DISTINCT p.order_id) AS count FROM package_master AS pm JOIN packages AS p ON p.order_id = pm.reference_id WHERE pm.is_active = 1 AND pm.is_delete = 0 AND pm.type = 1", nativeQuery = true)
	Integer getAllBaseCount();

	@Query(value = "select count(distinct(a.order_id)) as count from addonpackage as a join package_master pm on pm.reference_id=a.order_id where pm.is_active=1 and is_delete=0 and pm.type=2", nativeQuery = true)
	Integer getAllAddonCount();

	@Query(value = "select mso_amount  from package_master where reference_id=:productid and type=:type and cas_type=:castype", nativeQuery = true)
	Double getMsoAmountByProductIdTypeAndCastype(int productid, int type, int castype);

	@Query(value = "select customer_amount  from package_master where reference_id=:productid and type=:type and cas_type=:castype", nativeQuery = true)
	Double getCustomeramountByProductIdTypeAndCastype(int productid, int type, int castype);

	@Query(value = "select coalesce((SELECT COUNT(lcm.id) AS count FROM package_master pm INNER JOIN lco_commission_master lcm ON pm.type = lcm.product_type AND pm.reference_id = lcm.product_id WHERE lcm.isDistributor = 1  AND lcm.lco_group_id = :lcogroupid AND pm.id = :packageid),0) as count", nativeQuery = true)
	Integer checkThisPackIsUnderDistributorGroup(int lcogroupid, int packageid);

	@Query(nativeQuery = true)
	PackageInformation getPerDayAmountUnderDistributorGroup(int packageid, int lcogroupid);

	@Query(nativeQuery = true)
	PackageInformation getPerDayAmountComm(int packageid);

	@Query(value = "SELECT (pm.mso_amount + lcm.commission_value)/30 as msoamount FROM package_master pm INNER JOIN lco_commission_master lcm ON pm.type = lcm.product_type AND pm.reference_id = lcm.product_id WHERE lcm.lco_group_id = :lcogroupid AND lcm.isDistributor = 1 AND pm.id = :packageid", nativeQuery = true)
	Double getTotalMsoAmountUnderDistributorGroup(int lcogroupid, int packageid);

	@Query(nativeQuery = true)
	PackageInformation getPackInfoByLcogrupidPackidAndDays(int lcogroupid, int packid, int days);

	@Query(nativeQuery = true)
	PackageInformation getPackInfoByLcogrouidPackidOpIdRetailerIdAndDays(int lcogroupid, int packid, int retailerid,
			int opid, int days);

	@Query(nativeQuery = true)
	PackageInformation getPackInfoByPackidAndDays(int pmId, int days);

	@Query(nativeQuery = true)
	PackageInformation getLcoPackInfoByForLcoGroupIdPackIdAndDays(int pmId, int lcoGroupId, int days);

	@Query(nativeQuery = true)
	PackageInformation getLcoPackInfoByOpIdRetailerIdPackIdLcogroupIdAndDays(int opId, int retailerId, int packageId,
			int days, int lcoGroupId);

	@Query(nativeQuery = true)
	List<PackageMaster> getPackageMasterListByType(int type);

	@Query(nativeQuery = true)
	List<PackageMaster> getPackageMasterListByTypeAndCastype(int type, int castype);

	@Query(nativeQuery = true)
	List<PackageMaster> getPackageMasterList();

	@Query(nativeQuery = true)
	List<PackageMaster> getPackageMasterListAndCastype(int castype);

	@Query(value = "select count(lcm.id) as count from  package_master pm, lco_commission_master lcm where lcm.isDistributor=0 and pm.type=lcm.product_type and pm.reference_id=lcm.product_id and lcm.lco_group_id=:lcogroupid and pm.id=:packid", nativeQuery = true)
	Integer checkThisPackUnderLcoGroup(int lcogroupid, int packid);

	@Query(value = " SELECT pm.cas_product_id FROM package_master AS pm JOIN packages AS pk ON pk.order_id = pm.reference_id WHERE pm.type = :type AND pm.reference_id = :orderid AND pm.cas_type = :castype", nativeQuery = true)
	Integer getCasproductidByOrderidAndcastypeAndType(int orderid, int castype, int type);

	@Query(nativeQuery = true)
	List<WeeklySubscriptionDTO> getWeeklyActiveySubscriberReport(String todate);

	@Query(nativeQuery = true)
	List<WeeklySubscriptionDTO> getWeeklyDeactiveySubscriberReport(String todate);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateAllOperatorActiveAllProductSubscriptionReport(String date);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateCasewiseAllOperatorActiveAllProductSubscriptionReport(
			String date, int castype);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateOperatorwiseActiveAllProductwiseSubscriptionReport(String date,
			int operatorid);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateCasewiseOperatorwiseActiveAllProductwiseSubscriptionReport(
			String date, int operatorid, int castype);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateAllOperatorDectiveAllProductSubscriptionReport(String date);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateCasewiseAllOperatorDectiveAllProductSubscriptionReport(
			String date, int castype);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateOperatorwiseDectiveAllProductwiseSubscriptionReport(String date,
			int operatorid);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateCasewiseOperatorwiseDectiveAllProductwiseSubscriptionReport(
			String date, int operatorid, int castype);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getBaselistByCastype(int castype);

	@Query(nativeQuery = true)
	List<DashboardPackageDTO> getDashboardReceptionBaseReport();

	@Query(nativeQuery = true)
	List<DashboardPackageDTO> getDashboardAllBaseReport();

	@Query(nativeQuery = true)
	List<DashboardPackageDTO> getDashboardReceptionAddonReport();

	@Query(nativeQuery = true)
	List<DashboardPackageDTO> getDashboardAllAddonReport();

	@Query(nativeQuery = true)
	List<DashboardChannelDTO> getDashboardPayChannelReport();

	@Query(nativeQuery = true)
	List<DashboardChannelDTO> getDashboardFTAChannelReport();

	@Query(value = "SELECT sph.new_package_id AS id, pm.product_name, cm.cas_name FROM subscriber_package_history sph JOIN package_master pm ON sph.new_package_id = pm.id JOIN cas_master cm ON pm.cas_type = cm.id WHERE pm.is_delete = 0 AND DATE(sph.created_date) <=:date1 AND DATE(sph.expiry_date) >=:date1 AND cm.isactive = 1 AND pm.type =:type GROUP BY sph.new_package_id, cm.id", nativeQuery = true)
	List<Object[]> findWeekOverallProductReport(int type, String date1);

	@Query(value = "SELECT COUNT(id) AS count   FROM subscriber_package_history WHERE id IN ( SELECT MAX(id) FROM subscriber_package_history WHERE DATE(created_date) <= :date GROUP BY smartcard) AND DATE(created_date) <= :date	AND DATE(expiry_date) >= :date   AND new_package_id = :packageId", nativeQuery = true)
	int countByPackageIdAndDate(int packageId, String date);

	@Query(value = "SELECT COUNT(s.smartcard) FROM subscriber_addonpackage_history s WHERE s.id IN (SELECT MAX(h.id) FROM subscriber_addonpackage_history h WHERE SUBSTRING(h.prev_date, 1, 10) <= :date GROUP BY h.smartcard, h.addon_new_package_id) AND s.addon_new_package_id = :packageId AND SUBSTRING(s.prev_date, 1, 10) <= :date AND s.castype = :casType AND SUBSTRING(s.updated_date, 1, 10) >= :date", nativeQuery = true)
	int getAddOnPackageCount(int packageId, String date, int casType);

	@Query(value = "select * from package_master where type=:type and rate>0 order by product_name", nativeQuery = true)
	List<PackageMaster> getAddonpackageList(int type);

	@Query(value = "SELECT fd.count AS count1, sd.count AS count2, fd.id, UPPER(fd.product_name) AS product_name, UPPER(ca.cas_name) AS cas_name FROM cas_master ca, (SELECT COUNT(*) AS count, pm.product_name, pm.id FROM alacarte_history sph JOIN package_master pm ON sph.new_product_id = pm.reference_id WHERE sph.id IN (SELECT MAX(id)FROM alacarte_history WHERE DATE(log_date) <= :wdate1 GROUP BY smartcard, new_product_id) AND sph.castype = pm.cas_type AND DATE(sph.log_date) <= :wdate1 AND DATE(sph.expiry_date) >= :wdate1 AND pm.type =:type GROUP BY pm.cas_type, pm.id) AS fd, (SELECT COUNT(*) AS count, pm.id, sph.castype FROM alacarte_history sph JOIN package_master pm ON sph.new_product_id = pm.reference_id WHERE sph.id IN (SELECT MAX(id) FROM alacarte_history WHERE DATE(log_date) <= :wdate2 GROUP BY smartcard, new_product_id) AND sph.castype = pm.cas_type AND DATE(sph.log_date) <= :wdate2 AND DATE(sph.expiry_date) >= :wdate2 AND pm.type =:type GROUP BY pm.cas_type, pm.id) AS sd WHERE fd.id = sd.id AND ca.id = sd.castype GROUP BY sd.id, sd.castype", nativeQuery = true)
	List<Object[]> getSecondWeekAlacarteData(int type, String wdate1, String wdate2);

	@Query(value = "SELECT fd.count AS count1, sd.count AS count2, td.count AS count3, fd.id, UPPER(fd.product_name) AS product_name, UPPER(ca.cas_name) AS cas_name FROM cas_master ca, (SELECT COUNT(*) AS count, pm.product_name, pm.id FROM alacarte_history sph JOIN package_master pm ON sph.new_product_id = pm.reference_id WHERE sph.id IN (SELECT MAX(id) FROM alacarte_history WHERE DATE(log_date) <= :wdate1 GROUP BY smartcard, new_product_id) AND sph.castype = pm.cas_type AND DATE(sph.log_date) <= :wdate1 AND DATE(sph.expiry_date) >= :wdate1 AND pm.type =:type GROUP BY pm.cas_type, pm.id) AS fd, (SELECT COUNT(*) AS count, pm.id FROM alacarte_history sph JOIN package_master pm ON sph.new_product_id = pm.reference_id WHERE sph.id IN (SELECT MAX(id) FROM alacarte_history WHERE DATE(log_date) <= :wdate2 GROUP BY smartcard, new_product_id) AND sph.castype = pm.cas_type AND DATE(sph.log_date) <= :wdate2 AND DATE(sph.expiry_date) >= :wdate2 AND pm.type =:type GROUP BY pm.cas_type, pm.id) AS sd, (SELECT COUNT(*) AS count, pm.id, sph.castype FROM alacarte_history sph JOIN package_master pm ON sph.new_product_id = pm.reference_id WHERE sph.id IN (SELECT MAX(id)FROM alacarte_history WHERE DATE(log_date) <= :wdate3 GROUP BY smartcard, new_product_id) AND sph.castype = pm.cas_type AND DATE(sph.log_date) <= :wdate3 AND DATE(sph.expiry_date) >= :wdate3 AND pm.type =:type GROUP BY pm.cas_type, pm.id) AS td WHERE fd.id = sd.id AND sd.id = td.id AND td.id = fd.id AND ca.id = td.castype GROUP BY td.id, td.castype", nativeQuery = true)
	List<Object[]> getThirdWeekAlacarteData(int type, String wdate1, String wdate2, String wdate3);

	@Query(value = "SELECT fd.count AS count1, sd.count AS count2, td.count AS count3, ld.count AS count4, fd.id, UPPER(fd.product_name) AS product_name, UPPER(ca.cas_name) AS cas_name FROM cas_master ca, (SELECT COUNT(sph.id) AS count, pm.product_name, pm.id FROM alacarte_history sph JOIN package_master pm ON sph.new_product_id = pm.reference_id WHERE sph.id IN (SELECT MAX(id) FROM alacarte_history WHERE DATE(log_date) <= :wdate1 GROUP BY smartcard, new_product_id) AND sph.castype = pm.cas_type AND DATE(sph.log_date) <= :wdate1 AND DATE(sph.expiry_date) >= :wdate1 AND pm.type = :type GROUP BY pm.cas_type, pm.id) AS fd, (SELECT COUNT(sph.id) AS count, pm.id FROM alacarte_history sph JOIN package_master pm ON sph.new_product_id = pm.reference_id WHERE sph.id IN (SELECT MAX(id) FROM alacarte_history WHERE DATE(log_date) <= :wdate2 GROUP BY smartcard, new_product_id) AND sph.castype = pm.cas_type AND DATE(sph.log_date) <= :wdate2 AND DATE(sph.expiry_date) >= :wdate2 AND pm.type = :type GROUP BY pm.cas_type, pm.id) AS sd, (SELECT COUNT(*) AS count, pm.id FROM alacarte_history sph JOIN package_master pm ON sph.new_product_id = pm.reference_id WHERE sph.id IN (SELECT MAX(id) FROM alacarte_history WHERE DATE(log_date) <= :wdate3 GROUP BY smartcard, new_product_id) AND sph.castype = pm.cas_type AND DATE(sph.log_date) <= :wdate3 AND DATE(sph.expiry_date) >= :wdate3 AND pm.type = :type GROUP BY pm.cas_type, pm.id) AS td, (SELECT COUNT(*) AS count, pm.id, sph.castype FROM alacarte_history sph JOIN package_master pm ON sph.new_product_id = pm.reference_id WHERE sph.id IN (SELECT MAX(id) FROM alacarte_history WHERE DATE(log_date) <= :wdate4 GROUP BY smartcard, new_product_id) AND pm.cas_type = sph.castype AND DATE(sph.log_date) <= :wdate4 AND DATE(sph.expiry_date) >= :wdate4 AND pm.type = :type GROUP BY pm.cas_type, pm.id) AS ld WHERE fd.id = sd.id AND sd.id = td.id AND td.id = fd.id AND fd.id = ld.id AND sd.id = ld.id AND td.id = ld.id AND ca.id = ld.castype GROUP BY ld.id, ld.castype", nativeQuery = true)
	List<Object[]> getLastWeekAlacarteData(int type, String wdate1, String wdate2, String wdate3, String wdate4);

	@Query(value = "SELECT fd.count AS count1, fd.id, UPPER(fd.product_name) AS product_name, UPPER(ca.cas_name) AS cas_name FROM cas_master ca, (SELECT COUNT(*) AS count, pm.product_name, pm.id, sph.castype FROM alacarte_history sph JOIN package_master pm ON sph.new_product_id = pm.reference_id WHERE sph.id IN (SELECT MAX(id) FROM alacarte_history WHERE DATE(log_date) <= :wdate1 GROUP BY smartcard, new_product_id) AND sph.castype = pm.cas_type AND DATE(sph.log_date) <= :wdate1 AND DATE(sph.expiry_date) >= :wdate1 AND pm.type =:type GROUP BY sph.castype, pm.id) AS fd WHERE ca.id = fd.castype GROUP BY fd.id, fd.castype", nativeQuery = true)
	List<Object[]> getFirstWeekAlacarteData(int type, String wdate1);

	@Query(nativeQuery = true)
	List<OverallReportDTO> getBaseData(int month, int year);

	@Query(value = "select coalesce(group_concat(id),'0') as productid from package_master where find_in_set(reference_id,:list) and cas_type=:castype and type=:type", nativeQuery = true)
	String packageIdList(String list, int castype, int type);

	@Query(value = "select count(*) as count from package_master where cas_product_id=:casproductid and cas_type=:castype and type=:type and reference_id!=:referenceid", nativeQuery = true)
	Integer getbyReferenceCasTypeAndCasproductid(int referenceid, int castype, int type, int casproductid);

	@Query(value = "select count(*) as count from package_master where cas_product_id=:casproductid and cas_type=:castype  and reference_id!=:referenceid", nativeQuery = true)
	Integer getbyReferenceCasAndCasproductid(int referenceid, int castype, int casproductid);

	@Query(value = "select coalesce((select coalesce(id,0) as  id from package_master where reference_id=:id and cas_type=:castype and type=:type),0) as id", nativeQuery = true)
	Integer getpackageId(int id, int castype, int type);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getExpiryAlacartedetailsBySmartcard(String smartcard);

	@Query(nativeQuery = true)
	List<PackageMaster> getAllBaseByCastypeTypeAndProductListPackid(int castype, int type, String productlist,
			int packageid);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getBaseListAdminByTypeCastype(int type, int castype);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getBaseListAdminByTypeCastypeExceptPackid(int type, int castype, int packageid);

	@Query(value = "SELECT COUNT(o.id) FROM overall_broadcaster_report o WHERE o.month = :month AND o.year = :year", nativeQuery = true)
	int countByMonthAndYear(int month, int year);

	@Query(nativeQuery = true)
	List<OverallReportDTO> getpackagelistGroupwise(int month, int year, int broadcasterid, int type);

	@Query(nativeQuery = true)
	List<OverallReportDTO> getpackagelistCombined(int month, int year, int broadcasterid, int type);

	@Query(nativeQuery = true)
	List<OverallReportDTO> getpackagelistCombinedCasewise(int month, int year, int broadcasterid, int type,
			int castype);

	@Query(nativeQuery = true)
	List<OverallReportDTO> getpackagelistGroupCasewise(int month, int year, int broadcasterid, int type, int castype);

	@Query(nativeQuery = true)
	OverallReportDTO getaddonwiseGrouped(int month, int year, int refid, int type, int castype);

	@Query(nativeQuery = true)
	OverallReportDTO getaddonwiseCombined(int month, int year, int refid, int type);

	@Query(value = "select * from package_master where  reference_id=:refid and type=:type and cas_type=:castype", nativeQuery = true)
	PackageMaster GetByReferenceIdbytypename(int refid, int type, int castype);

	@Query(nativeQuery = true)
	List<OverallReportDTO> getAddonpackageSkyvision(int month, int year, String productname, int type);

	//
	@Query(nativeQuery = true)
	PackageInformation getPerDayAmountUnderSublcoGroup(int sublcogroupid, int packageid);

	@Query(nativeQuery = true)
	List<OverallReportDTO> getpackagelistCaswise(int broadcasterid, int type, int castype);

	@Query(nativeQuery = true)
	List<OverallReportDTO> getpackagelist(int broadcasterid, int type);

	@Query(nativeQuery = true)
	List<OverallReportDTO> getAddonlistCaswise(int broadcasterid, int type, int castype);

	@Query(nativeQuery = true)
	List<OverallReportDTO> getAddonlist(int broadcasterid, int type);

	@Modifying
	@Transactional
	@Query(value = "update package_master set updated_date = now(),tax=:tax,lco_commission=:lcocommission,customer_amount=:customeramount,mso_amount=:msoamount where reference_id=:referenceid  and type=:type", nativeQuery = true)
	int updateCasProduct(double tax, double lcocommission, double customeramount, double msoamount, int referenceid,
			int type);

//	@Query(value = "select count(am.id) as count from addonpackage_mst am where am.smartcard=:smartcard", nativeQuery = true)
//	Integer getTotalAddonCount(String smartcard);

//	@Query(value="select count(id) as count from alacarte where smartcard=:smartcard",nativeQuery = true)
//	Integer getTotalAlacarte(String smartcard);

	@Query(value = "select coalesce((SELECT coalesce((LENGTH(sr.new_alacarte) - LENGTH(REPLACE(sr.new_alacarte, ',', '')) + 1),0) AS new_alacarte_count FROM smartcard_recharge sr  WHERE sr.smartcard = :smartcard AND sr.new_expiry_date < NOW() AND sr.new_alacarte IN (select id from package_master where type=3 and cas_type=:castype and reference_id in(SELECT channel_id FROM alacarte WHERE smartcard=:smartcard AND expiry_date < NOW())) ORDER BY sr.id DESC LIMIT 1),0) as new_alacarte_count", nativeQuery = true)
	Integer getTotalAlacarteExpiry(String smartcard, int castype);

	@Query(value = "select coalesce((SELECT coalesce((LENGTH(sr.new_alacarte) - LENGTH(REPLACE(sr.new_alacarte, ',', '')) + 1),0) AS new_alacarte_count FROM smartcard_recharge sr  WHERE sr.smartcard = :smartcard AND sr.new_expiry_date > NOW() AND sr.new_alacarte IN (select id from package_master where type=3 and cas_type=:castype and reference_id in(SELECT channel_id FROM alacarte WHERE smartcard=:smartcard AND expiry_date > NOW())) ORDER BY sr.id DESC LIMIT 1),0) as new_alacarte_count", nativeQuery = true)
	Integer getTotalAlacarteNotExpiry(String smartcard, int castype);

	@Query(value = "select coalesce((SELECT case when new_addon='0' or new_addon is null or new_addon='' then 0 else (LENGTH(new_addon) - LENGTH(REPLACE(new_addon, ',', '')) + 1) end  AS new_addon_count FROM smartcard_recharge WHERE smartcard = :smartcard ORDER BY id DESC LIMIT 1),0) as new_addon", nativeQuery = true)
	Integer getTotalAddon(String smartcard);

	@Query(value = "select coalesce((SELECT CASE WHEN new_alacarte = '0' OR new_alacarte IS NULL OR new_alacarte = '' THEN 0 ELSE LENGTH(new_alacarte) - LENGTH(REPLACE(new_alacarte, ',', '')) + 1 END AS new_alacarte_count FROM smartcard_recharge WHERE smartcard = :smartcard ORDER BY id DESC LIMIT 1),0) as new_alacarte_count", nativeQuery = true)
	Integer getTotalAlacartes(String smartcard);

	@Query(value = "select coalesce((select coalesce((SELECT coalesce((LENGTH(sr.new_addon) - LENGTH(REPLACE(sr.new_addon, ',', '')) + 1),0) AS new_addon_count FROM smartcard_recharge sr  WHERE sr.smartcard = :smartcard AND sr.new_expiry_date > NOW() AND sr.new_addon IN (SELECT package_id FROM addonpackage_mst WHERE smartcard=:smartcard AND expiry_date > NOW()) ORDER BY sr.id DESC LIMIT 1),0) as new_addon_count),0) as new_addon_count", nativeQuery = true)
	Integer getNotExpiryAddonCount(String smartcard);

	@Query(value = "select coalesce((SELECT  coalesce((LENGTH(sr.new_addon) - LENGTH(REPLACE(sr.new_addon, ',', '')) + 1),0) AS new_addon_count FROM smartcard_recharge sr  WHERE sr.smartcard = :smartcard AND sr.new_expiry_date < NOW() AND sr.new_addon IN (SELECT package_id FROM addonpackage_mst WHERE smartcard=:smartcard AND expiry_date < NOW()) ORDER BY sr.id DESC LIMIT 1),0) as new_addon_count", nativeQuery = true)
	Integer getExpiryAddonCount(String smartcard);

	@Query(value = "select*from package_master where id=:packageid", nativeQuery = true)
	PackageMaster getByPackageId(int packageid);

	@Query(value = "SELECT pm.cas_product_id FROM package_master AS pm JOIN addonpackage AS pk ON pk.order_id = pm.reference_id WHERE pm.type = :type AND pm.reference_id = :orderid AND pm.cas_type = :castype", nativeQuery = true)
	Integer getCasproductidByOrderidAndcastypeAndAddonType(int orderid, int castype, int type);

	@Query(value = "select id,type,product_name,cas_product_id,(mso_amount/30) as mso_amount,(lco_commission/30) as lco_commission,(rate/30) as rate,(customer_amount/30) as customer_amount,(tax/30) as tax,reference_id from package_master where type=:type and reference_id=:referenceid and cas_type=:castype group by reference_id,id,type,product_name,cas_product_id,mso_amount,lco_commission,rate,customer_amount,tax", nativeQuery = true)
	Map<String, Object> getPackageDetailsByReferenceid(int referenceid, int castype, int type);

	@Query(value = "select pm.id,pm.type,pm.product_name,pm.cas_product_id,coalesce((pm.rate/30),0) as rate,coalesce((pm.tax/30),0) as tax,coalesce(pm.customer_amount,0) as customer_amount,coalesce(lcm.commission_value,0) as commission_value,lcm.is_percentage,pm.reference_id from  package_master pm join lco_commission_master lcm on lcm.product_id=pm.reference_id and lcm.product_type=pm.type where lcm.lco_group_id=:lcogroupid and pm.reference_id=:referenceid group by reference_id", nativeQuery = true)
	Map<String, Object> getProductDetailsUnderLcoGroup(int referenceid, int lcogroupid);

	@Query(value = "select id,type,product_name,cas_product_id,coalesce((mso_amount/30),0) as mso_amount,coalesce((lco_commission/30),0) as lco_commission,coalesce((rate/30),0) as rate,coalesce((customer_amount/30),0) as customer_amount,coalesce((tax/30),0) as tax,reference_id,1 as days from package_master where type=1 and cas_type=1 and reference_id=:referenceid group by reference_id", nativeQuery = true)
	Map<String, Object> getProductDetailsNotUnderLcoGroup(int referenceid);

	@Query(value = "SELECT coalesce(group_concat(p.id),'0') as id FROM package_master AS pm JOIN addonpackage AS p ON p.order_id = pm.reference_id WHERE  pm.cas_type = :castype AND pm.type = :type AND pm.is_delete = FALSE AND pm.is_active = 1 and p.is_active=1 AND find_in_set(p.id,:productlist) ORDER BY pm.product_name", nativeQuery = true)
	String getAllAddonIdByCastypeTypeAndProductList(int castype, int type, String productlist);

	@Query(nativeQuery = true)
	List<PackageInformation> getPerdaySublcoAmountLcoGroup(List<Integer> channellist, int lcogroupid, int days);

	@Query(nativeQuery = true)
	List<PackageInformation> getPerdaySublcoAmountNotInLcoGroup(List<Integer> channellist, int days);

	@Query(nativeQuery = true)
	List<PackageInformation> getPerdaySublcoAmountForOther(List<Integer> channellist, int retailerid, int days);

	@Query(value = "select coalesce(product_name,'-') as product_name from package_master where id=:packageid", nativeQuery = true)
	String getPackageNameById(int packageid);

	@Query(value = "SELECT COALESCE((SELECT extra1 FROM package_master WHERE cas_product_id =:casproductid AND type = 1 AND cas_type = 2),0) AS extra1", nativeQuery = true)
	String getBundlePackageByCasproductId(int casproductid);

	@Query(value = " SELECT pk.package_id FROM packages pk JOIN package_master AS pm ON  pm.reference_id=pk.order_id  WHERE pm.type = :type AND pm.cas_product_id = :casproductid", nativeQuery = true)
	Integer getPackageidByCasproductidAndType(int casproductid, int type);

	@Query(value = "select cas_product_id from package_master pm join addonpackage ap on ap.order_id=pm.reference_id where pm.id=:packageid and pm.type=:type and pm.cas_type=:castype", nativeQuery = true)
	Integer getCasproductidByPackidTypeCastype(int packageid, int type, int castype);

	@Query(value = "SELECT COALESCE((SELECT extra1 FROM package_master WHERE cas_product_id =:casproductid AND type = 1 AND cas_type = 2),0) AS extra1", nativeQuery = true)
	Integer getBundleCasproductId(int casproductid);

	@Query(value = "SELECT pm.id as id,pm.product_name as product_name,pm.cas_product_id as cas_product_id, if(lcm.is_percentage,((pm.mso_amount+((pm.mso_amount/100) * lcm.commission_value))/30),(pm.mso_amount+lcm.commission_value)/30) as mso_amount,pm.type as type, round((pm.rate / 30),2) AS rate,round((pm.tax / 30),2) AS tax, (pm.customer_amount/30) as customer_amount,(lcm.commission_value/30) as lco_commission,lcm.is_percentage as ispercentage,pm.reference_id as reference_id,0 as days,false as calendarrecharge,:commission as commission FROM package_master pm INNER JOIN lco_commission_master lcm ON pm.type = lcm.product_type AND pm.reference_id = lcm.product_id WHERE lcm.isDistributor = 1 AND lcm.lco_group_id = :lcogroupid AND pm.id = :packageid", nativeQuery = true)
	Map<String, Object> getPackageByLcogroupidPackid(int lcogroupid, int packageid, double commission);

//	@Query(value="select product_name as product_name, id,(mso_amount/30) as mso_amount,(tax/30) as tax,(rate/30) as rate,(lco_commission/30) as lco_commission,cas_product_id as cas_product_id,reference_id as reference_id,(customer_amount/30) as customer_amount,type,CASE WHEN type = 1 THEN 'BASE' WHEN type =2 THEN 'ADDON' ELSE 'ALACARTE' END AS producttypename,false as calendarrecharge,:commission as commission from package_master  where id=:packageid",nativeQuery = true)
//	Map<String, Object>getPackageByPackageId(int packageid,double commission);

	@Query(value = "select id,type,product_name,cas_product_id,coalesce((mso_amount/30),0) as mso_amount,coalesce((lco_commission/30),0) as lco_commission,coalesce((rate/30),0) as rate,coalesce((customer_amount/30),0) as customer_amount,coalesce((tax/30),0) as tax,reference_id,1 as days,:commission as commission from package_master where type=1 and cas_type=1 and reference_id=:referenceid group by reference_id", nativeQuery = true)
	Map<String, Object> getProductDetailsNotUnderLcoGroupByRefidCommission(int referenceid, double commission);

	@Query(value = "select pm.id,pm.type,pm.product_name,pm.cas_product_id,coalesce((pm.rate/30),0) as rate,coalesce((pm.tax/30),0) as tax,coalesce(pm.customer_amount,0) as customer_amount,coalesce(lcm.commission_value,0) as commission_value,lcm.is_percentage,pm.reference_id,:commission as commission from  package_master pm join lco_commission_master lcm on lcm.product_id=pm.reference_id and lcm.product_type=pm.type where lcm.lco_group_id=:lcogroupid and pm.reference_id=:referenceid group by reference_id", nativeQuery = true)
	Map<String, Object> getProductDetailsUnderLcoGroupByRefLcoCom(int referenceid, int lcogroupid, double commission);

	@Query(value = "select id,type,product_name,cas_product_id,coalesce((mso_amount/30),0) as mso_amount,coalesce((lco_commission/30),0) as lco_commission,coalesce((rate/30),0) as rate,coalesce((customer_amount/30),0) as customer_amount,coalesce((tax/30),0) as tax,reference_id,1 as days,0 as commission from package_master where type=1 and cas_type=1 and reference_id=:referenceid group by reference_id", nativeQuery = true)
	Map<String, Object> getProductDetailsNotUnderLcoGroupByRefid(int referenceid);

	@Query(nativeQuery = true)
	OverallReportDTO getChannelwiseGrouped(int month, int year, int refid, int type, int castype);

	@Query(nativeQuery = true)
	OverallReportDTO getChannelwiseCombined(int month, int year, int refid, int type);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateReceptionAllOperatorActiveAllProductSubscriptionReport(
			String date);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateReceptionCasewiseAllOperatorActiveAllProductSubscriptionReport(
			String date, int castype);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateReceptionOperatorwiseActiveAllProductwiseSubscriptionReport(
			String date, int operatorid);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateReceptionCasewiseOperatorwiseActiveAllProductwiseSubscriptionReport(
			String date, int operatorid, int castype);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateReceptionAllOperatorDectiveAllProductSubscriptionReport(
			String date);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateReceptionCasewiseAllOperatorDectiveAllProductSubscriptionReport(
			String date, int castype);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateReceptionOperatorwiseDectiveAllProductwiseSubscriptionReport(
			String date, int operatorid);

	@Query(nativeQuery = true)
	List<AsonDateProductwiseSubscriptionDTO> getAsonDateReceptionCasewiseOperatorwiseDectiveAllProductwiseSubscriptionReport(
			String date, int operatorid, int castype);

	@Query(value = "select coalesce((select coalesce(id,0) as id from package_master where reference_id=:referenceid and cas_type=:castype and type=:type),0) as id", nativeQuery = true)
	Integer getIdByOrderidCasType(int referenceid, int castype, int type);

	@Query(value = "select sum(mso_amount/30) as mso_amount from package_master  where id in :id", nativeQuery = true)
	Double getPerdayMsoamount(List<Integer> id);

	@Query(value = "select coalesce(is_delete,0) as is_delete from package_master where id=:packageid", nativeQuery = true)
	Integer getIsdeleteByPackageId(int packageid);

	@Query(value = "select*from package_master where is_delete=false order by type", nativeQuery = true)
	List<PackageMaster> getallActivePackages();

	@Query(value = "select*from package_master where cas_product_id=:casproductid and is_delete=false order by type", nativeQuery = true)
	List<PackageMaster> getPackageListByCasproductid(int casproductid);

	@Query(value = "select count(*) as count from package_master where reference_id=:referenceid and cas_product_id=:casproductid and cas_type=:castype and type=:type", nativeQuery = true)
	int getcountbyReferenceCasAndType(int referenceid, int castype, int type, int casproductid);

	@Query(value = "SELECT  pm.id,pm.product_name AS productname,COALESCE(COUNT(rl.id), 0) AS count FROM  package_master pm LEFT JOIN retailer_recharge_log rl  ON rl.product_id = pm.id AND DATE(rl.log_date) >=:fromdate AND DATE(rl.log_date) <= :todate WHERE pm.is_delete = false  AND pm.type = 1 GROUP BY  pm.id, pm.product_name ORDER BY pm.id", nativeQuery = true)
	List<Map<String, Object>> getDateWiseSublcoPackageActivationCount(String fromdate, String todate);

	@Query(value = "select coalesce(round(sum(customer_amount),2),0) as customeramount from (select round((pm.rate+pm.tax),2) as customer_amount from smartcard_package as sp, package_master as pm where smartcard=:smartcard and sp.expiry_date>now()  and pm.id=sp.package_id and pm.type=1 and pm.cas_type=1 union select round((pm.rate+pm.tax),2) as customer_amount from addonpackage_mst as am, package_master as pm where smartcard=:smartcard and am.package_id= pm.id and pm.type=2  and am.expiry_date>now() and pm.cas_type=1 union select round((pm.rate+pm.tax),2) as customer_amount from alacarte as al,package_master as pm where smartcard=:smartcard and pm.reference_id=al.channel_id and pm.type=3  and al.expiry_date>now() and pm.cas_type=1) as combined", nativeQuery = true)
	BigDecimal getAllPackageCustomerAmountBySmartcard(String smartcard);

	@Query(value = "select coalesce((select coalesce(id,0) as id from package_master where reference_id=:referenceid and cas_type=:castype and type=:type and is_delete=0),0) as id", nativeQuery = true)
	Integer getActivePackIdByReferenceCasAndType(int referenceid, int castype, int type);

	@Query(value = "SELECT  COALESCE(CASE WHEN sr.new_alacarte = '0' OR sr.new_alacarte IS NULL OR sr.new_alacarte = '' THEN 0 ELSE LENGTH(sr.new_alacarte) - LENGTH(REPLACE(sr.new_alacarte, ',', '')) + 1 END, 0) AS tcount,COALESCE(SUM(CASE WHEN sr.new_expiry_date > NOW() AND sr.new_alacarte IN (SELECT id FROM package_master WHERE type = 3 AND cas_type = :castype AND reference_id IN (SELECT channel_id FROM alacarte WHERE smartcard = :smartcard AND expiry_date > NOW())) THEN LENGTH(sr.new_alacarte) - LENGTH(REPLACE(sr.new_alacarte, ',', '')) + 1 ELSE 0  END), 0) AS notexpirycount,COALESCE(SUM(CASE WHEN sr.new_expiry_date < NOW() AND sr.new_alacarte IN (SELECT id FROM package_master WHERE type = 3 AND cas_type = :castype AND reference_id IN (SELECT channel_id FROM alacarte WHERE smartcard = :smartcard AND expiry_date < NOW())) THEN LENGTH(sr.new_alacarte) - LENGTH(REPLACE(sr.new_alacarte, ',', '')) + 1 ELSE 0  END), 0) AS expirycount FROM smartcard_recharge sr WHERE sr.smartcard = :smartcard ORDER BY sr.id DESC LIMIT 1", nativeQuery = true)
	AddonAlacarteCountDetails getAlacartecount(String smartcard, int castype);

	@Query(value = "SELECT  COALESCE(CASE WHEN sr.new_addon = '0' OR sr.new_addon IS NULL OR sr.new_addon = '' THEN 0  ELSE LENGTH(sr.new_addon) - LENGTH(REPLACE(sr.new_addon, ',', '')) + 1 END, 0) AS tcount,COALESCE(CASE WHEN sr.new_expiry_date > NOW() AND sr.new_addon IN (SELECT package_id FROM addonpackage_mst WHERE smartcard = :smartcard AND expiry_date > NOW()) THEN LENGTH(sr.new_addon) - LENGTH(REPLACE(sr.new_addon, ',', '')) + 1 ELSE 0  END, 0) AS notexpirycount,COALESCE(CASE WHEN sr.new_expiry_date < NOW() AND sr.new_addon IN (SELECT package_id FROM addonpackage_mst WHERE smartcard = :smartcard AND expiry_date < NOW()) THEN LENGTH(sr.new_addon) - LENGTH(REPLACE(sr.new_addon, ',', '')) + 1  ELSE 0  END, 0) AS expirycount FROM smartcard_recharge sr WHERE sr.smartcard = :smartcard ORDER BY sr.id DESC LIMIT 1", nativeQuery = true)
	AddonAlacarteCountDetails getAddoncount(String smartcard);

	@Query(value = "select coalesce((select coalesce(count(p.package_id),0) as count from package_master pm join packages p on p.order_id=pm.reference_id where  pm.id=:packageid and pm.type=:type and pm.is_delete=0 and pm.is_active=1 and p.operator_list not like :operatorid),0) as count", nativeQuery = true)
	Integer checkProductAvailable(int packageid, int operatorid, int type);

	@Query(value = "select *,round(rate+tax,2) as cusstomeramount,round((rate+tax)-lco_commission,2) as submsocommission from package_master where id=:id", nativeQuery = true)
	PackageMaster getPackageMasterById(int id);

	@Query(nativeQuery = true)
	List<PackageInformation> getPackageInfoSmartcard(String productlist, int castype);

	@Query(value = "SELECT COALESCE(GROUP_CONCAT(DISTINCT pm.id ORDER BY pm.id), '0') AS productlist FROM lco_commission_master lcm JOIN package_master pm  ON lcm.product_id = pm.reference_id  AND lcm.product_type = pm.type WHERE pm.cas_type = :castype AND ((lcm.lco_group_id = :lcogroupid AND lcm.isDistributor = :isdistributor) OR (lcm.lco_group_id = 1 AND lcm.isDistributor = false))", nativeQuery = true)
	String getPackIdByLcogroupIdAndCastypeDistributor(int lcogroupid, int castype, boolean isdistributor);

	@Query(value = "select cas_type from package_master  where id=:id", nativeQuery = true)
	Integer getCastypeByPackageid(int id);
	
	
	@Query(value = "select id,type,product_name,cas_product_id,coalesce((mso_amount/30),0) as mso_amount,coalesce((lco_commission/30),0) as lco_commission,coalesce((rate/30),0) as rate,coalesce((customer_amount/30),0) as customer_amount,coalesce((tax/30),0) as tax,reference_id,1 as days,:commission as commission from package_master where type=:packagetype and cas_type=1 and reference_id=:referenceid group by reference_id", nativeQuery = true)
	Map<String, Object> getProductDetailsNotUnderLcoGroupByRefidComPacktype(int referenceid, double commission,int packagetype);
	
	
	@Query(value = "select id,type,product_name,cas_product_id,coalesce((mso_amount/30),0) as mso_amount,coalesce((lco_commission/30),0) as lco_commission,coalesce((rate/30),0) as rate,coalesce((customer_amount/30),0) as customer_amount,coalesce((tax/30),0) as tax,reference_id,1 as days,:commission as commission from package_master where type=:packagetype and cas_type=1 and reference_id=:referenceid group by reference_id", nativeQuery = true)
	Map<String, Object> getProductDetailsNotUnderLcoGroupByRefidCommPackagetype(int referenceid, double commission,int packagetype);
	
	
	@Query(value = "select id,type,product_name,cas_product_id,coalesce((mso_amount/30),0) as mso_amount,coalesce((lco_commission/30),0) as lco_commission,coalesce((rate/30),0) as rate,coalesce((customer_amount/30),0) as customer_amount,coalesce((tax/30),0) as tax,reference_id,1 as days,0 as commission from package_master where type=:packagetype and cas_type=1 and reference_id=:referenceid group by reference_id", nativeQuery = true)
	Map<String, Object> getProductDetailsNotUnderLcoGroupByRefidPackagetype(int referenceid,int packagetype);
	
	@Query(value = "select * from package_master  where find_in_set(id,:channellist) and type=:type", nativeQuery = true)
	List<PackageMaster> getAddonListBychannelistType(String channellist, int type);
	
	@Query(value = "select coalesce((select count(*) as count from package_master where cas_product_id=:referenceid and type=:type),0) as count", nativeQuery = true)
	int getcountByProductIdType(int referenceid, int type);
	
	@Query(value = "select coalesce((select coalesce(cas_product_id,0) as id from package_master  where find_in_set(id,:channellist) and type=:type),0) as id", nativeQuery = true)
	Integer getBasedProductIdBychannelist(String channellist, int type);
	

	@Query(value = "select cas_product_id from package_master pm where find_in_set(id,:packageid) and pm.type=:type and pm.cas_type=:castype", nativeQuery = true)
	List<Integer> getCasproductidByPackidTypeCastype(String packageid, int type, int castype);
	
}
