package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.ridsys.rsms.models.DiscountMst;

import javax.transaction.Transactional;

@Repository
public interface DiscountMstRepository extends JpaRepository<DiscountMst, Integer> {
	@Query(value = "SELECT COUNT(d.id) FROM discount_mst d WHERE d.operator_id = :opId AND d.package_id = :packageId AND d.smartcard = :smartcard", nativeQuery = true)
	int countByOperatorAndPackageAndSmartcard(@Param("opId") int opId, @Param("packageId") int packageId,
			@Param("smartcard") String smartcard);

	@Query(value = "SELECT COUNT(d.id) FROM discount_mst d WHERE d.operator_id = :opId AND d.package_id = :packageId AND d.area_id = :areaId", nativeQuery = true)
	int countByOperatorAndPackageAndArea(@Param("opId") int opId, @Param("packageId") int packageId,
			@Param("areaId") int areaId);

	@Query(value = "SELECT COUNT(d.id) FROM discount_mst d WHERE d.operator_id = :opId AND d.package_id	 = :packageId AND d.area_id =0 and sub_discount_type=:discounttype", nativeQuery = true)
	int countByOperatorAndPackageAndAreaZero(@Param("opId") int opId, @Param("packageId") int packageId,int discounttype);

	@Query(value = "SELECT CASE WHEN d.isPercentage = true THEN :mrp * (d.discount_value / 100) ELSE d.discount_value END FROM discount_mst d WHERE d.smartcard = :smartcard AND d.package_id = :packageId AND d.operator_id = :operatorId", nativeQuery = true)
	Optional<Double> findDiscountBySmartcard(@Param("smartcard") String smartcard, @Param("packageId") int packageId,
			@Param("operatorId") int operatorId, @Param("mrp") double mrp);

	@Query(value = "SELECT CASE WHEN d.isPercentage = true THEN :mrp * (d.discount_value / 100) ELSE d.discount_value END FROM discount_mst d WHERE d.area_id = :areaId AND d.package_id = :packageId AND d.operator_id = :operatorId", nativeQuery = true)
	Optional<Double> findDiscountByAreaId(@Param("areaId") int areaId, @Param("packageId") int packageId,
			@Param("operatorId") int operatorId, @Param("mrp") double mrp);

	@Query(value = "SELECT CASE WHEN d.isPercentage = true THEN :mrp * (d.discount_value / 100) ELSE d.discount_value END FROM discount_mst d WHERE d.area_id = 0 AND d.package_id = :packageId AND d.operator_id = :operatorId and sub_discount_type=:discounttype", nativeQuery = true)
	Optional<Double> findDiscountDefault(@Param("packageId") int packageId, @Param("operatorId") int operatorId,
			@Param("mrp") double mrp,@Param("discounttype")int discounttype);

	@Modifying
	@Transactional
	@Query(value = "update discount_mst set discount_value=0,updated_date =now() where operator_id =:operatorid", nativeQuery = true)
	Integer ResetDiscount(int operatorid);

	@Query(value = "select count(id) as count from discount_mst where operator_id=:operatorid and package_id=:packageid and sub_discount_type=:discounttype and no_of_month=:month and ismsodiscount=:ismsodiscount", nativeQuery = true)
	Integer getCountByOperatoridPackAndPlanIsMso(int operatorid, int discounttype, int month,int packageid,boolean ismsodiscount);

	@Query(value = "select count(id) as count from discount_mst where operator_id=:operatorid and package_id=:packageid and sub_discount_type=:discounttype and no_of_month=:month", nativeQuery = true)
	Integer getCountByOperatoridPackAndPlan(int operatorid, int discounttype, int month,int packageid);

	
	@Query(value = "select coalesce(discount_value,0) as discountvalue,discount_value,ispercentage from discount_mst where sub_discount_type=:discounttype and no_of_month=:month and package_id=:packageid and operator_id=:operatorid", nativeQuery = true)
	Double getDiscountvalueBy(int operatorid, int discounttype, int month, int packageid);
	
	@Query(value="select pm.id as pmId,p.package_id as packid,p.package_rate as packagerate,((pm.mso_amount + lc.commission_value) + dc.commission) as subdisamt,lc.commission_value as discommission,lc.id as lcmid, lc.product_id as productid,pm.product_name as productname,(pm.mso_amount + lc.commission_value) as msoamount, dc.commission as subdiscommission,pm.customer_amount as customeramount,( pm.rate + pm.tax ) as taxwithrate from package_master as pm join lco_commission_master as lc on lc.product_type=pm.type and lc.product_id=pm.reference_id join packages as p on p.order_id=pm.reference_id join distributorCommission as dc on dc.packageid=p.package_id where  lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid and pm.is_delete =0 and  pm.type=1  and dc.distributorid=:distributorid and dc.operatorid=:operatorid and isDistributor=true group by  p.package_id union select pm.id as pmId,p.package_id as packid,p.package_rate as packagerate,(pm.mso_amount + lc.commission_value) as subdisamt,lc.commission_value as discommission,lc.id as lcmid, lc.product_id as productid,pm.product_name as productname,(pm.mso_amount + lc.commission_value) as msoamount,0 as subdiscommission,pm.customer_amount as customeramount,( pm.rate + pm.tax ) as taxwithrate from lco_commission_master as lc join package_master as pm on pm.type=lc.product_type and lc.product_id=pm.reference_id join packages as p on p.order_id=pm.reference_id  where  lc.product_id>0  and lc.isactive=1 and lc.lco_group_id=:lcogroupid and pm.is_delete =0 and pm.is_active=1 and pm.type=1  and  p.package_id not in (select packageid from distributorCommission where operatorid=:operatorid and distributorid=:distributorid) and isDistributor=true group by  p.package_id",nativeQuery = true)
	List<Map<String, Object>>getRateBySubMso(int operatorid,int distributorid,int lcogroupid);
	
//	@Query(value="select p.package_id,p.order_id,p.package_rate,pm.customer_amount,if(lc.commission_value=0,pm.lco_commission,lc.commission_value) as lco_commission,dm.discount_value,dm.ispercentage,if(dm.ispercentage=1,(pm.customer_amount-((dm.discount_value/100)*p.package_rate)),(pm.customer_amount-dm.discount_value))  as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,round((pm.mso_amount+lc.commission_value),2) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p,discount_mst as dm  where lc.isDistributor=true and   pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id=dm.package_id and dm.operator_id=:operatorid and  dm.area_id=:areaid  group by lc.id union select p.package_id,p.order_id,p.package_rate,pm.customer_amount,if(lc.commission_value=0,pm.lco_commission,lc.commission_value) as lco_commission,0 as discount_value,0 as ispercentage,pm.customer_amount as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,round((pm.mso_amount+lc.commission_value),2) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p where lc.isDistributor=true and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id not in (select package_id from discount_mst where area_id=:areaid and operator_id=:operatorid) group by lc.id",nativeQuery = true)
//	List<Map<String, Object>> getDiscountDetailsByOpidLcogroupAreaDis(int operatorid,int areaid,int lcogroupid);
	
	@Query(value="select dm.id as did,dm.commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,if(lc.commission_value=0,pm.lco_commission,pm.lco_commission - lc.commission_value) as lco_commission,dm.discount_value,dm.ispercentage,if(dm.ispercentage=1,(pm.customer_amount-((dm.discount_value/100)*p.package_rate)),(pm.mso_amount+lc.commission_value+dm.commission))  as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,round((pm.mso_amount+lc.commission_value),2) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p,discount_mst as dm  where lc.isDistributor=true and   pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id=dm.package_id and dm.operator_id=:operatorid and  dm.area_id=:areaid and dm.sub_discount_type=:discounttype  group by lc.id union select 0 as did,0 as commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,if(lc.commission_value=0,pm.lco_commission,pm.lco_commission- lc.commission_value) as lco_commission,0 as discount_value,0 as ispercentage,pm.customer_amount as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,round((pm.mso_amount+lc.commission_value),2) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p where lc.isDistributor=true and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id not in (select package_id from discount_mst where area_id=:areaid and operator_id=:operatorid) group by lc.id",nativeQuery = true)
	List<Map<String, Object>> getDiscountDetailsByOpidLcogroupAreaDis(int operatorid,int areaid,int lcogroupid,int discounttype);
	
	
//	@Query(value="select p.package_id,p.order_id,p.package_rate,pm.customer_amount,if(lc.commission_value=0,pm.lco_commission,lc.commission_value) as lco_commission,dm.discount_value,dm.ispercentage,if(dm.ispercentage=1,(pm.customer_amount-((dm.discount_value/100)*p.package_rate)),(pm.customer_amount-dm.discount_value))  as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,round((pm.mso_amount+lc.commission_value),2) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p,discount_mst as dm  where lc.isDistributor=true and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and p.package_id=dm.package_id and dm.operator_id=:operatorid and  dm.smartcard=:smartcard  and pm.type=1 group by lc.id union select p.package_id,p.order_id,p.package_rate,pm.customer_amount,if(lc.commission_value=0,pm.lco_commission,lc.commission_value) as lco_commission,0 as discount_value,0 as ispercentage,pm.customer_amount as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,round((pm.mso_amount+lc.commission_value),2) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p where lc.isDistributor=true and pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id not in (select package_id from discount_mst where smartcard=:smartcard and operator_id=:operatorid) group by lc.id",nativeQuery = true)
//	List<Map<String, Object>> getDiscountDetailssmartcardDis(int operatorid,int lcogroupid,String smartcard);
	
	@Query(value="select dm.id as did,dm.commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,if(lc.commission_value=0,pm.lco_commission,pm.lco_commission - lc.commission_value) as lco_commission,dm.discount_value,dm.ispercentage,if(dm.ispercentage=1,(pm.customer_amount-((dm.discount_value/100)*p.package_rate)),(pm.mso_amount+lc.commission_value+dm.commission))   as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,round((pm.mso_amount+lc.commission_value),2) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p,discount_mst as dm  where lc.isDistributor=true and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and p.package_id=dm.package_id and dm.operator_id=:operatorid and  dm.smartcard=:smartcard  and pm.type=1 and dm.sub_discount_type=:discounttype group by lc.id union select 0 as did,0 as commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,if(lc.commission_value=0,pm.lco_commission,pm.lco_commission - lc.commission_value) as lco_commission,0 as discount_value,0 as ispercentage,pm.customer_amount as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,round((pm.mso_amount+lc.commission_value),2) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p where lc.isDistributor=true and pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id not in (select package_id from discount_mst where smartcard=:smartcard and operator_id=:operatorid) group by lc.id",nativeQuery = true)
	List<Map<String, Object>> getDiscountDetailssmartcardDis(int operatorid,int lcogroupid,String smartcard,int discounttype);
	
	
	@Query(value="select sm.id,sm.customer_name,sm.mobile_no,amt.name area_name,smt.name street_name,sa.smartcard,sa.boxid,cm.cas_name from subscriber_accounts as sa left join subscriber_mst as sm on sm.id=sa.sub_id left join area_mst amt on amt.id=sm.area_id left join street_mst smt on smt.id=sm.street_id left join cas_master cm on cm.id=sa.castype where sm.operator_id=:operatorid",nativeQuery = true)
	List<Map<String, Object>> getOperatorWiseDisctounDetails(int operatorid);
	
//	@Query(value="select dm.commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,lc.commission_value as lco_commission,dm.discount_value,dm.ispercentage,if(dm.ispercentage=1,(pm.customer_amount-((dm.discount_value/100)*p.package_rate)),(pm.mso_amount+dm.commission))  as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p,discount_mst as dm  where lc.isDistributor=false and   pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id=dm.package_id and dm.operator_id=:operatorid and  dm.area_id=:areaid  group by lc.id union select 0 as commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,lc.commission_value as lco_commission,0 as discount_value,0 as ispercentage,pm.customer_amount as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p where lc.isDistributor=false and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1  and p.package_id not in (select package_id from discount_mst where area_id=:areaid and operator_id=:operatorid) group by lc.id",nativeQuery = true)
//	List<Map<String, Object>> getDiscountDetailsByOpidLcogroupArea(int operatorid,int areaid,int lcogroupid);
	
	@Query(value="select dm.id as did,dm.commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,lc.commission_value as commission_value,pm.lco_commission as lco_commission,dm.discount_value,dm.ispercentage,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) +dm.commission    as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as mso_amount from lco_commission_master as lc, package_master as pm,packages as p,discount_mst as dm  where lc.isDistributor=false and dm.sub_discount_type=:discounttype and  dm.ismsodiscount=0 and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id=dm.package_id and dm.operator_id=:operatorid and  dm.area_id=:areaid  and pm.type=1 group by lc.id union select 0 as did,0 as commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,lc.commission_value as commission_value,pm.lco_commission as lco_commission,0 as discount_value,0 as ispercentage,pm.customer_amount as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as mso_amount from lco_commission_master as lc, package_master as pm,packages as p where lc.isDistributor=false and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and pm.type=1 and p.package_id not in (select package_id from discount_mst where area_id=:areaid and operator_id=:operatorid) group by lc.id",nativeQuery = true)
	List<Map<String, Object>> getDiscountDetailsByOpidLcogroupArea(int operatorid,int areaid,int lcogroupid,int discounttype);
	
//	@Query(value="select dm.commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,lc.commission_value as lco_commission,dm.discount_value,dm.ispercentage,if(dm.ispercentage=1,(pm.customer_amount-((dm.discount_value/100)*p.package_rate)),(pm.mso_amount+dm.commission))  as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p,discount_mst as dm  where lc.isDistributor=false and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id=dm.package_id and dm.operator_id=:operatorid and  dm.smartcard=:smartcard   group by lc.id union select 0 as commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,lc.commission_value as lco_commission,0 as discount_value,0 as ispercentage,pm.customer_amount as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as mso_amount,lc.commission_value from lco_commission_master as lc, package_master as pm,packages as p where lc.isDistributor=false and pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id not in (select package_id from discount_mst where smartcard=:smartcard and operator_id=:operatorid) group by lc.id",nativeQuery = true)
//	List<Map<String, Object>> getDiscountDetailssmartcard(int operatorid,int lcogroupid,String smartcard);
	
	@Query(value="select dm.id as did,dm.commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,lc.commission_value as commission_value,pm.lco_commission as lco_commission,dm.discount_value,dm.ispercentage,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) +dm.commission   as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as mso_amount from lco_commission_master as lc, package_master as pm,packages as p,discount_mst as dm  where lc.isDistributor=false and dm.sub_discount_type=:discounttype and dm.ismsodiscount=0 and  pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and p.package_id=dm.package_id and dm.operator_id=:operatorid and  dm.smartcard=:smartcard  and pm.type=1 group by lc.id union select 0 as did,0 as commission,p.package_id,p.order_id,p.package_rate,pm.customer_amount,lc.commission_value as commission_value,pm.lco_commission as lco_commission,0 as discount_value,0 as ispercentage,pm.customer_amount as cusdiscprice,lc.id, lc.product_id,pm.product_name,pm.type,if(lc.is_percentage=0,round((pm.customer_amount-lc.commission_value),2),round((pm.customer_amount-(pm.rate/100*lc.commission_value)),2)) as mso_amount from lco_commission_master as lc, package_master as pm,packages as p where lc.isDistributor=false and pm.reference_id=lc.product_id and pm.type=lc.product_type and lc.product_id>0  and lc.isactive=1 and  lc.lco_group_id=:lcogroupid  and pm.is_delete =0 and  p.order_id=pm.reference_id and pm.type=1 and pm.type=1 and p.package_id not in (select package_id from discount_mst where smartcard=:smartcard and operator_id=:operatorid) group by lc.id",nativeQuery = true)
	List<Map<String, Object>> getDiscountDetailssmartcard(int operatorid,int lcogroupid,String smartcard,int discounttype);
	
	@Query(value="select commission,id,discount_value from discount_mst where operator_id=:operatorid and package_id=:packageid and no_of_month=:month and sub_discount_type=:discounttype and ismsodiscount=:ismsodiscount",nativeQuery = true)
	Map<String, Object> getDiscountDetailsByOpidMonthDistype(int operatorid,int packageid,int month,int discounttype,boolean ismsodiscount);
	
	@Query(value="select * from discount_mst where operator_id=:operatorid and package_id=:packageid and no_of_month=:month and sub_discount_type=:discounttype and ismsodiscount=:ismsodiscount",nativeQuery = true)
	DiscountMst getDiscountDetailsByOpidMonthDistypePackid(int operatorid,int packageid,int month,int discounttype,boolean ismsodiscount);
	
	@Query(value="select * from discount_mst where operator_id=:operatorid and package_id=:packageid and area_id=:areaid and sub_discount_type=:discounttype and ismsodiscount=:ismsodiscount",nativeQuery = true)
	DiscountMst getDiscountDetailsByOpidPackidAreaid(int operatorid,int packageid,int areaid,int discounttype,boolean ismsodiscount);
	
	@Query(value="select * from discount_mst where operator_id=:operatorid and package_id=:packageid and smartcard=:smartcard and sub_discount_type=:discounttype and ismsodiscount=:ismsodiscount",nativeQuery = true)
	DiscountMst getDiscountDetailsByOpidPackidSmartcard(int operatorid,int packageid,String smartcard,int discounttype,boolean ismsodiscount);
	
	@Query(value = "select count(id) as count from discount_mst where  package_id in :packageid and sub_discount_type=:discounttype and no_of_month=:month and ismsodiscount=true", nativeQuery = true)
	Integer getCountByOperatoridPackAndPlanMsodiscount( int discounttype, int month,List<Integer> packageid);	
	
	@Query(value = "select coalesce(discount_value,0) as discountvalue,discount_value,ispercentage from discount_mst where sub_discount_type=:discounttype and no_of_month=:month and package_id in :packageid  and ismsodiscount=true", nativeQuery = true)
	Double getDiscountvalueByOpDisMonPackMso(int discounttype, int month, List<Integer> packageid);
	
	@Query(value = "SELECT COUNT(d.id) FROM discount_mst d WHERE d.operator_id = :opId AND d.package_id = :packageId AND d.area_id = :areaId and sub_discount_type=:discounttype and ismsodiscount=:ismsodiscount", nativeQuery = true)
	int countByOperatorPackageAreaAndDistype(@Param("opId") int opId, @Param("packageId") int packageId,
			@Param("areaId") int areaId,@Param("discounttype") int discounttype,@RequestParam("ismsodiscount") boolean ismsodiscount);
	
	@Query(value = "SELECT COUNT(d.id) FROM discount_mst d WHERE d.operator_id = :opId AND d.package_id = :packageId AND d.smartcard = :smartcard and sub_discount_type=:discounttype and ismsodiscount=:ismsodiscount", nativeQuery = true)
	int countByOperatorPackageSmartcardAndDistype(@Param("opId") int opId, @Param("packageId") int packageId,
			@Param("smartcard") String smartcard,@Param("discounttype")int discounttype,@RequestParam("ismsodiscount") boolean ismsodiscount);
	
	@Query(value="select id,package_id,commission,discount_value from discount_mst where operator_id=:operatorid and ismsodiscount=false",nativeQuery = true)
	List<Map<String, Object>>getAllDiscountListByOpid(int operatorid);
	
	@Query(value="select*from discount_mst where id=:id",nativeQuery = true)
	DiscountMst getDiscountById(int id);
	
	@Query(value="select id,package_id,commission,discount_value,operator_id from discount_mst where operator_id=:operatorid and package_id=:packageid and ismsodiscount=false",nativeQuery = true)
	List<Map<String, Object>>getAllDiscountListByOpidPackid(int operatorid,int packageid);
	
	@Query(value="select id,package_id,commission,discount_value,operator_id from discount_mst where package_id=:packageid and ismsodiscount=false",nativeQuery = true)
	List<Map<String, Object>>getAllDiscountListByPackid(int packageid);
	
	@Query(value="select coalesce(commission,0.00) as commission from discount_mst where operator_id=:operatorid and package_id=:packageid and smartcard=:smartcard and sub_discount_type=:discounttype and ismsodiscount=:ismsodiscount",nativeQuery = true)
	double getCommissionValue(int operatorid,int packageid,String smartcard,int discounttype,boolean ismsodiscount);
	
	@Query(value = "select coalesce(commission,0.00) as commission from discount_mst where operator_id=:operatorid and package_id=:packageid and area_id=:areaid and sub_discount_type=:discounttype and ismsodiscount=:ismsodiscount", nativeQuery = true)
	double getCommissionValueByAreaid(int operatorid,int packageid,int areaid,int discounttype,boolean ismsodiscount);
	
	@Query(value = "select coalesce(commission,0.00) as commission from discount_mst where operator_id=:operatorid and package_id=:packageid  and sub_discount_type=:discounttype and ismsodiscount=:ismsodiscount", nativeQuery = true)
	double getCommissionValueByAreaidOpid(int operatorid,int packageid,int discounttype,boolean ismsodiscount);
	
}
