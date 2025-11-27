package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.LcoCommissionDTO;
import com.ridsys.rsms.models.LcoCommissionMaster;

import javax.transaction.Transactional;

@Repository
public interface LcoCommissionMasterRepository extends JpaRepository<LcoCommissionMaster, Integer> {
	@Query(value = "select * from lco_commission_master where ((product_id=:product_id and product_type=:type)  and  lco_group_id=:lcogroupid) or (product_type=0 and product_id=0) order by product_id desc limit 1", nativeQuery = true)
	LcoCommissionMaster getcommissionvalue(int type, int product_id, int lcogroupid);

	@Modifying
	@Transactional
	@Query(value = "update lco_commission_master set commission_value=:customer_amount,is_percentage=:ispercentage,product_name=:packagename,updated_date=:date where product_id=:productid and product_type=:type and lco_group_id=:lcogroupid", nativeQuery = true)
	int update(double customer_amount, boolean ispercentage, int lcogroupid, int productid, int type,
			String packagename, String date);

	@Query(value = "select * from lco_commission_master where product_id=:product_id and product_type=:type and lco_group_id=:lcogroupid order by product_id desc", nativeQuery = true)
	LcoCommissionMaster getLcocommission(int type, int product_id, int lcogroupid);

	@Query(value = "select count(id) as count from lco_commission_master WHERE product_id=:packageid and lco_group_id=:lcogroupid", nativeQuery = true)
	Integer getCountBySharepaidUser(int packageid, int lcogroupid);

	@Query(nativeQuery = true)
	List<LcoCommissionMaster> getlcoCommissionlistBylcogroupId(int lcogroupid);

	@Query(nativeQuery = true)
	LcoCommissionMaster getLcoCommissionDetailsById(int id);

	@Query(value = "select*from lco_commission_master where product_id=:productid and product_type=:producttype", nativeQuery = true)
	LcoCommissionMaster getLcoCommissionDetails(int productid, int producttype);

	@Modifying
	@Transactional
	@Query(value = " update lco_commission_master set commission_value =:commission,is_percentage=:ispercentage,updated_date = now() where id = :id", nativeQuery = true)
	int updateLcoCommissionValue(double commission, boolean ispercentage, int id);

	@Query(nativeQuery = true)
	List<LcoCommissionDTO> getBaseProductMembsershipDetailsByProductTypeAndLcogroupId(int producttype, int lcogroupid);

	@Query(nativeQuery = true)
	List<LcoCommissionDTO> getAddonProductMembsershipDetailsByProductTypeAndLcogroupId(int producttype, int lcogroupid);

	@Query(nativeQuery = true)
	List<LcoCommissionDTO> getAlacartProductMembershipDetailsByProductTypeAndLcogroupId(int producttype,
			int lcogroupid);

	@Query(value = "select * from lco_commission_master where product_id=:productid and product_type=:producttype and lco_group_id=:lcogroupid and isDistributor=false", nativeQuery = true)
	LcoCommissionMaster getLcoCommissionByProductIdProductTypeGroupId(int productid, int producttype, int lcogroupid);

	@Query(nativeQuery = true)
	List<LcoCommissionMaster> getDistributorCommissionlistBylcogroupId(int lcogroupid);

	@Query(nativeQuery = true)
	List<LcoCommissionDTO> getDistributorBaseProductMembsershipDetailsByProductTypeAndLcogroupId(int producttype,
			int lcogroupid);

	@Query(nativeQuery = true)
	List<LcoCommissionDTO> getDistributorAddonProductMembsershipDetailsByProductTypeAndLcogroupId(int producttype,
			int lcogroupid);

	@Query(nativeQuery = true)
	List<LcoCommissionDTO> getDistributorAlacartProductMembershipDetailsByProductTypeAndLcogroupId(int producttype,
			int lcogroupid);

	@Query(value = "select count(id) as count from lco_commission_master WHERE product_id=:packageid and lco_group_id=:lcogroupid and product_type=:producttype", nativeQuery = true)
	Integer getCountByProductIdProductTypeAndLcogroupid(int packageid, int lcogroupid,int producttype);
	
	@Query(value = "select count(id) as count from lco_commission_master WHERE product_id=:packageid  and product_type=:producttype and lco_group_id=:lcogroupid and isDistributor=true", nativeQuery = true)
	Integer getCountByProductIdProductType(int packageid,int producttype,int lcogroupid);
	
	@Query(value = "select count(id) as count from lco_commission_master WHERE product_id=:packageid and product_type=:producttype and lco_group_id=:lcogroupid and isDistributor=false", nativeQuery = true)
	Integer getCountByProductIdProductTypeLcogroupid(int packageid,int producttype,int lcogroupid);
	
	@Query(value = "select * from lco_commission_master where product_id=:productid and product_type=:producttype and lco_group_id=:lcogroupid and isDistributor=:isdis", nativeQuery = true)
	LcoCommissionMaster getLcoCommissionByProductIdProductTypeGroupIdIsDis(int productid, int producttype, int lcogroupid,boolean isdis);

	
}
