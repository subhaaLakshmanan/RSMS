package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.models.AddonPackage;

import javax.transaction.Transactional;

@Repository
public interface addonpackageRepository extends JpaRepository<AddonPackage, Integer> {
	@Query(value = "select count(*) as count from addonpackage where order_id=:orderid", nativeQuery = true)
	int getcountbyOrderId(int orderid);

	@Query(value = "select count(*) as count from addonpackage where addon_package_name=:addon_package_name", nativeQuery = true)
	int getcountbyPackagename(String addon_package_name);

	@Query(value = "select id from addonpackage order by id desc limit 1", nativeQuery = true)
	int getlastid();

	@Query(value = "select * from addonpackage where id=:id", nativeQuery = true)
	AddonPackage getaddonbyid(int id);
	
	@Query(value="select * from addonpackage where addon_package_name=:addonpackagename",nativeQuery = true)
	AddonPackage getAddonpackageByAddonpackagename(String addonpackagename);

	@Query(value = "select count(*) as count from addonpackage where addon_package_name=:addon_package_name and id!=:id", nativeQuery = true)
	int getcountbyPackagenameAndid(String addon_package_name, int id);

	@Query(value = "update addonpackage set addon_package_logo=:packlogo where id=:id", nativeQuery = true)
	boolean updateaddonlogo(String packlogo, int id);

	@Query(value = "select id,created_date,if(created_by is null,0,created_by)as created_by,updated_date,is_active,addon_package_name,addon_package_rate,addon_channel_list,addon_package_description,addon_package_logo,if(mso_id is null,0,mso_id) as mso_id,order_id,broadcaster_id,operator_list from addonpackage where is_active=true", nativeQuery = true)
	List<AddonPackage> getallactivelist();

	@Query(value = "select group_concat(id) as id from addonpackage where find_in_set(order_id,:orderlist)", nativeQuery = true)
	String addonidlist(String orderlist);

//@Query(value="select ap.addon_package_name,round(ap.addon_package_rate,2) as rate,ap.order_id,ap.is_active from combo_packages cp,addonpackage ap where cp.package_id=:packageid and cp.package_type=:packagetype and cp.reference_id=ap.id  and cp.product_type=:producttype order by addon_package_name",nativeQuery = true)
	@Query(nativeQuery = true)
	List<AddonPackage> getReferenceById(int packageid, int packagetype, int producttype);

	@Query(value = "select if(replace(group_concat(addon_channel_list),',,','') is null or replace(group_concat(addon_channel_list),',,','')='',0,replace(group_concat(addon_channel_list),',,','')) as list from addonpackage where find_in_set(id,:addonlist)", nativeQuery = true)
	String getaddonchanlist(String addonlist);
	
	@Query(value="SELECT REPLACE(GROUP_CONCAT(addon_channel_list), ',,', '') AS list FROM addonpackage WHERE find_in_set(id,:addonlist)",nativeQuery = true)
	String getAddonChanList(String addonlist);

	@Query(value = "select if(replace(group_concat(addon_channel_list),',,','') is null or replace(group_concat(addon_channel_list),',,','')='',0,replace(group_concat(addon_channel_list),',,','')) as list from addonpackage where id=:addonid", nativeQuery = true)
	String getaddonchanlistByid(int addonid);
	
	@Query(value="SELECT REPLACE(GROUP_CONCAT(addon_channel_list), ',,', '') AS list FROM addonpackage WHERE id = :addonid",nativeQuery = true)
	String getAddonChanListById(int addonid);

//@Query(value="select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and id not in(:addonlist) and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null",nativeQuery = true)
	@Query(nativeQuery = true)
	List<AddonPackage> getavilablechan(String chanlist, String addonlist, int producttype);
	
	@Query(nativeQuery = true)
	List<AddonPackage> getavilablechans(String chanlist, String addonlist, int producttype,int id);

//@Query(value="select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and id not in(:addonlist) and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null and broadcaster_id=:broadcasterid",nativeQuery = true)
	@Query(nativeQuery = true)
	List<AddonPackage> getavilablechanbyChAddBroad(String chanlist, String addonlist, int broadcasterid,
			int producttype);

	@Query(nativeQuery = true)
	List<AddonPackage> getaddonavilablechanbyChAddBroad(String chanlist, String addonlist, int broadcasterid,
			int producttype, int id);

//@Query(value="select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id in(select cp.reference_id from combo_packages cp,addonpackage ap where cp.package_id=:packageid and cp.package_type=:packagetype and cp.reference_id=ap.id  and cp.product_type=:producttype order by addon_package_name) and addon_channel_list is not nul",nativeQuery = true)
//	@Query(nativeQuery = true)
//	List<addonpackage> getaddedaddonlist(int packageid, int packagetype, int producttype);

	@Query(nativeQuery = true)
	List<AddonPackage> getaddoniddetails(String addonlist);

	@Query(nativeQuery = true)
	List<AddonPackage> getAddedaddonlist(int packageid, int packagetype, int producttype);

	@Modifying
	@Transactional
	@Query(value = "update addonpackage set addon_channel_list = :channellist,updated_date=now() where id =:id", nativeQuery = true)
	int updatechannellist(String channellist, int id);

	@Query(value = "select group_concat(addon_channel_list) channellist from addonpackage where id in (select package_id from combo_packages where reference_id=:id and package_type=:packagetype and product_type=:producttype)", nativeQuery = true)
	String getnotshownlist(int id, int packagetype, int producttype);

	@Query(nativeQuery = true)
	AddonPackage getById(int id);

	@Query(nativeQuery = true)
	AddonPackage getAddonIdDetails(int id);

	@Query(value = " select if(ap.addon_channel_list is null,'0',ap.addon_channel_list) as channellist from addonpackage ap join package_master pm on pm.reference_id=ap.order_id join addonpackage_mst am on am.package_id=pm.id where am.smartcard=:smartcard", nativeQuery = true)
	String getAddonChannellist(String smartcard);

	@Query(value = "select * from addonpackage where order_id=:orderid", nativeQuery = true)
	AddonPackage getChannellistByorderId(int orderid);
	
	@Query(nativeQuery = true)
	List<PackageMasterDTO>getAddonListByType();
	
	@Query(nativeQuery = true)
	String getOperatorListByProductid(int productid);
	
	@Modifying
	@Transactional
	@Query(value="update addonpackage set operator_list=:oplist where id=:productid",nativeQuery = true)
	int updateAddonpackageoplist(int productid,String oplist);
	
	@Query(value="select*from addonpackage where order_id=:orderid",nativeQuery = true)
	AddonPackage getAddonpackageByOrderId(int orderid);
	
	@Query(value="select coalesce(group_concat(id),'0') as id from addonpackage",nativeQuery = true)
	String getAddonPackageIds();
	
	@Query(value="select coalesce(group_concat(id),'0') as id from addonpackage where operator_list not like :operatorid",nativeQuery = true)
	String getAddonPackageIdOpertorid(String operatorid);
	
	@Query(value="select coalesce(group_concat(id),'0') as id from addonpackage where find_in_set(order_id,:list)",nativeQuery = true)
	String getIdListByOrderId(String list);
	
	@Modifying
	@Transactional
	@Query(value="update addonpackage set order_id=:orderid where order_id=:packageid",nativeQuery = true)
	int updateAddonOrderId(int orderid,int  packageid);

}
