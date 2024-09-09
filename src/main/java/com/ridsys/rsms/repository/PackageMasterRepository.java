package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.models.PackageMaster;

import jakarta.transaction.Transactional;

@Repository
public interface PackageMasterRepository extends JpaRepository<PackageMaster, Integer> {
	@Query(value = "select count(*) as count from package_master where cas_product_id=:productid and cas_type=:castype and type=:type", nativeQuery = true)
	int getcountbyProductCasAndType(int productid, int castype, int type);

	@Query(value = "select count(*) as count from package_master where cas_product_id=:productid and cas_type=:castype", nativeQuery = true)
	int getcountbyProductCas(int productid, int castype);

	@Query(value = "select * from package_master where reference_id=:referenceid and cas_type=:castype and type=:type", nativeQuery = true)
	int getcountbyReferenceCasAndType(int referenceid, int castype, int type);

	@Query(value = "select count(*) as count from package_master where (reference_id=:referenceid or cas_product_id=:referenceid) and type=:type", nativeQuery = true)
	int getcountbyReferenceAndType(int referenceid, int type);

	@Query(value = "select*from package_master order by id desc limit 1", nativeQuery = true)
	PackageMaster getlastid();

	@Query(value = "select count(*) as count from package_master where (reference_id=:casproductid or cas_product_id=:casproductid) and type=:type and reference_id!=:referenceid", nativeQuery = true)
	int getcountbyCasproductTypeRefercenId(int casproductid, int referenceid, int type);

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

	@Query(nativeQuery = true)
	int getcasproductid(int packageid, int castype);

	@Query(value = "select if(pk.channel_list is null,'0',pk.channel_list) as channellist from packages pk join package_master pm on pm.reference_id=pk.order_id join smartcard_package sp on sp.package_id=pm.id where sp.smartcard=:smartcard", nativeQuery = true)
	String getChannellist(String smartcard);

	@Query(nativeQuery = true)
	String getallChannellist(String smartcard);

	@Query(value = "select pm.id as id from package_master as pm , addonpackage_mst as am  where am.smartcard=:smartcard and am.package_id=pm.id and am.is_active=true and am.expiry_date>now()", nativeQuery = true)
	List<Integer> getallAddonPackages_id(String smartcard);

	@Query(value = "select *,round(rate+tax,2) as customer_amount,round((rate+tax)-lco_commission,2) as lco_amount from package_master where id=:id", nativeQuery = true)
	PackageMaster getById(int id);

	@Query(value = "select * from package_master where reference_id=:referenceid and cas_type=:castype and type=:type", nativeQuery = true)
	PackageMaster getByReferenceIdCastype(int referenceid, int castype, int type);

	@Query(value = "select  cas_product_id from package_master where cas_type=:castype and find_in_set(reference_id,:channelid) and type=:type  and is_delete=0", nativeQuery = true)
	List<Integer> getCasproductidlist(String channelid, int castype, int type);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getBaseSubscriptionDetails();

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAddonSubscriptionDetails();

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAlacarteSubscriptionDetails();

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getBaseProductReferenceDetails(int castype);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAddonProductReferenceDetails(int castype);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAlacarteProductReferenceDetails(int castype);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getallPackageListByType(int type);

	@Query(value = "select round((sum(customer_amount/30))*days,2) as customer_amount from package_master  where find_in_set(id,packageid)", nativeQuery = true)
	double perDayCustomerAmountByDays(String packageid, int days);

	@Query(value = "SELECT SUM(customer_amount / 30) as customeramount FROM package_master WHERE find_in_set(id,:channellist)", nativeQuery = true)
	Double findSumCustomerAmount(@Param("channellist") String channellist);

	@Query(value = "SELECT round(sum(customer_amount),2) as customeramount FROM package_master WHERE id IN (:packageid)", nativeQuery = true)
	Double getCustomerAmount(String packageid);

	@Query(value = "select count(lcm.id) as count from  package_master pm, lco_commission_master lcm where pm.type=lcm.product_type and pm.reference_id=lcm.product_id and lcm.lco_group_id=:lcogroupid and pm.id=:packid", nativeQuery = true)
	Integer checkPackUnderLcoGroup(int lcogroupid, int packid);

	@Query(value = "select (round((sum(if(lcm.is_percentage=0,round((pm.customer_amount-lcm.commission_value)/30,2),round((pm.customer_amount-(pm.rate/100*lcm.commission_value))/30,2)))),2))  as msoamount from package_master pm, lco_commission_master lcm  where pm.type=lcm.product_type and pm.reference_id=lcm.product_id and lcm.lco_group_id=:lcogroupid and pm.id=:packid", nativeQuery = true)
	double getTotalMsoAmountUnderLcoGroup(int packid, int lcogroupid);

	@Query(value = "select (mso_amount/30) as msoamount from package_master WHERE id = :id", nativeQuery = true)
	double getTotalMsoAmountComm(int id);

	int findReferenceIdById(int id);

	double findLcoCommissionById(int id);

	@Query(value = "SELECT ROUND((SUM(IF(lc.is_percentage=0, ROUND((pm.customer_amount-lc.commission_value),2),ROUND((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) /30)) * :days, 2) AS msoamount FROM package_master AS pm JOIN lco_commission_master AS lc ON pm.reference_id = lc.product_id WHERE pm.id = :pmId AND lc.lco_group_id = :lcoGroupId AND lc.isactive = 1 AND pm.is_delete = 0", nativeQuery = true)
	Double findMsoAmountForLcoGroup(int pmId, int lcoGroupId, int days);

	@Query(value = "SELECT ROUND((pm.mso_amount / 30) * :days, 2) AS mso_amount FROM package_master pm WHERE pm.id = :pmId", nativeQuery = true)
	Double findMsoAmount(int pmId, int days);

	@Query(value = "SELECT (IF(lc.is_percentage = 0, ROUND((pm.customer_amount-lc.commission_value),2),ROUND((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) / 30) * :days + ((sr.sublco_rate / 30) * :days) AS msoamount FROM sublco_rate sr JOIN package_master pm ON pm.reference_id = sr.package_id JOIN packages p ON p.package_id = sr.package_id JOIN lco_commission_master lc ON pm.reference_id = lc.product_id WHERE sr.operator_id = :opId AND sr.retailer_id = :retailerId AND sr.package_id = :packageId AND lc.lco_group_id = :lcoGroupId AND lc.isactive = 1 AND pm.is_delete = 0 GROUP BY p.package_id", nativeQuery = true)
	Double findSublcoRate(int opId, int retailerId, int packageId, int days, int lcoGroupId);

	@Query(value = "select sum(rate/30) as customeramount from package_master  where id IN (:channellist)", nativeQuery = true)
	double getCustomerPerDayRate(@Param("channellist") String channellist);

	@Query(value = "select sum(tax/30) as customeramount from package_master  where id IN (:channellist)", nativeQuery = true)
	double getCustomerPerDayTax(String channellist);

	PackageMaster findById(int id);

	@Query(value = "select * from package_master  where id=:id and cas_type=:castype", nativeQuery = true)
	PackageMaster getBycas(int id, int castype);

	@Query(name = "PackageInfo.getPerDayAmountUnderLcoGroup", nativeQuery = true)
	List<PackageInformation> getPerDayAmountUnderLcoGroup(int packid, int lcogroupid);

	@Query(value = "select id,type,product_name as productname,cas_product_id as casproductid,(mso_amount/30) as msoamount,(lco_commission/30) as lcocommission,(rate/30) as rate,(customer_amount/30) as customeramount,(tax/30) as tax,reference_id as referenceid from package_master  where id=:packid", nativeQuery = true)
	List<PackageInformation> getPerDayAmount(int packid);

	@Modifying
	@Transactional
	@Query(value = "update package_master set rate = :rate,updated_date = now(),cas_product_id=:casproductid,product_name=:productname,tax=:tax,lco_commission=:lcocommission,customer_amount=:customeramount,mso_amount=:msoamount where reference_id=:referenceid and cas_type=:castype  and type=:type", nativeQuery = true)
	int updateCasProduct_Rate(double rate, int casproductid, String productname, double tax, double lcocommission,
			double customeramount, double msoamount, int referenceid, int castype, int type);
	
	
}
