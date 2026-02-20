package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AddonPackDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.models.AddonPackage;

import javax.transaction.Transactional;

@Repository
public interface addonpackageRepository extends JpaRepository<AddonPackage, Integer> {
	@Query(value = "select coalesce((select count(*) as count from addonpackage where order_id=:orderid),0) as count", nativeQuery = true)
	int getcountbyOrderId(int orderid);

	@Query(value = "select count(*) as count from addonpackage where addon_package_name=:addon_package_name", nativeQuery = true)
	int getcountbyPackagename(String addon_package_name);

	@Query(value = "select id from addonpackage order by id desc limit 1", nativeQuery = true)
	int getlastid();

	@Query(value = "select * from addonpackage where id=:id", nativeQuery = true)
	AddonPackage getaddonbyid(int id);

	@Query(value = "select * from addonpackage where addon_package_name like :addonpackagename", nativeQuery = true)
	AddonPackage getAddonpackageByAddonpackagename(String addonpackagename);

	@Query(value = "select count(*) as count from addonpackage where addon_package_name=:addon_package_name and id!=:id", nativeQuery = true)
	int getcountbyPackagenameAndid(String addon_package_name, int id);

	@Query(value = "update addonpackage set addon_package_logo=:packlogo where id=:id", nativeQuery = true)
	boolean updateaddonlogo(String packlogo, int id);

	@Query(nativeQuery = true)
	List<AddonPackage> getallactivelist();
	
	@Query(nativeQuery = true)
	List<AddonPackage>getallAddonlistForOperator(String productlist);

	@Query(value = "select group_concat(id) as id from addonpackage where find_in_set(order_id,:orderlist)", nativeQuery = true)
	String addonidlist(String orderlist);

//@Query(value="select ap.addon_package_name,round(ap.addon_package_rate,2) as rate,ap.order_id,ap.is_active from combo_packages cp,addonpackage ap where cp.package_id=:packageid and cp.package_type=:packagetype and cp.reference_id=ap.id  and cp.product_type=:producttype order by addon_package_name",nativeQuery = true)
	@Query(nativeQuery = true)
	List<AddonPackage> getReferenceById(int packageid, int packagetype, int producttype);

	@Query(value = "select if(replace(group_concat(addon_channel_list),',,','') is null or replace(group_concat(addon_channel_list),',,','')='',0,replace(group_concat(addon_channel_list),',,','')) as list from addonpackage where find_in_set(id,:addonlist)", nativeQuery = true)
	String getaddonchanlist(String addonlist);

	@Query(value = "SELECT REPLACE(GROUP_CONCAT(addon_channel_list), ',,', '') AS list FROM addonpackage WHERE addon_channel_list IS NOT NULL AND addon_channel_list != '' AND addon_channel_list!='NULL' AND find_in_set(id,:addonlist)", nativeQuery = true)
	String getAddonChanList(String addonlist);

	@Query(value = "select if(replace(group_concat(addon_channel_list),',,','') is null or replace(group_concat(addon_channel_list),',,','')='',0,replace(group_concat(addon_channel_list),',,','')) as list from addonpackage where id=:addonid", nativeQuery = true)
	String getaddonchanlistByid(int addonid);

	@Query(value = "SELECT REPLACE(GROUP_CONCAT(addon_channel_list), ',,', '') AS list FROM addonpackage WHERE id = :addonid", nativeQuery = true)
	String getAddonChanListById(int addonid);

//@Query(value="select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and id not in(:addonlist) and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null",nativeQuery = true)
	@Query(nativeQuery = true)
	List<AddonPackage> getavilablechan(String chanlist, String addonlist, int producttype);

	@Query(nativeQuery = true)
	List<AddonPackage> getavilablechans(String chanlist, String addonlist, int producttype, int id);
	
//	@Query(nativeQuery = true)
//	List<AddonPackage> getavilablechans(String chanlist, String addonlist, int producttype, int id,String existaddonchanlist);

//@Query(value="select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and id not in(:addonlist) and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null and broadcaster_id=:broadcasterid",nativeQuery = true)
	@Query(nativeQuery = true)
	List<AddonPackage> getavilablechanbyChAddBroad(String chanlist, String addonlist, int broadcasterid,
			int producttype);

	@Query(nativeQuery = true)
	List<AddonPackage> getaddonavilablechanbyChAddBroad(String chanlist, String addonlist, int broadcasterid,
			int producttype, int id);
	
//	@Query(nativeQuery = true)
//	List<AddonPackage> getaddonavilablechanbyChAddBroad(String chanlist, String addonlist, int broadcasterid,
//			int producttype, int id,String existingaddonlist);
	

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
	List<PackageMasterDTO> getAddonListByType();

	@Query(nativeQuery = true)
	String getOperatorListByProductid(int productid);

	@Modifying
	@Transactional
	@Query(value = "update addonpackage set operator_list=:oplist where id=:productid", nativeQuery = true)
	int updateAddonpackageoplist(int productid, String oplist);

	@Query(value = "select*from addonpackage where order_id=:orderid", nativeQuery = true)
	AddonPackage getAddonpackageByOrderId(int orderid);

	@Query(value = "select coalesce(group_concat(id),'0') as id from addonpackage", nativeQuery = true)
	String getAddonPackageIds();

	@Query(value = "select coalesce(group_concat(id),'0') as id from addonpackage where operator_list not like :operatorid", nativeQuery = true)
	String getAddonPackageIdOpertorid(String operatorid);

	@Query(value = "select coalesce(group_concat(id),'0') as id from addonpackage where find_in_set(order_id,:list)", nativeQuery = true)
	String getIdListByOrderId(String list);

	@Modifying
	@Transactional
	@Query(value = "update addonpackage set order_id=:orderid where order_id=:packageid", nativeQuery = true)
	int updateAddonOrderId(int orderid, int packageid);

	@Query(value = "select broadcaster_id from addonpackage where order_id=:id", nativeQuery = true)
	int findBroadcasterIdByOrderid(int id);

	@Query(value = "select id from addonpackage where order_id=:id", nativeQuery = true)
	int findIdByOrderid(int id);

	@Query(value = "select a.order_id  as order_id from addonpackage as a ,broadcaster_master as b where b.id=a.broadcaster_id and a.id=:id and a.broadcaster_id=:broadcasterid", nativeQuery = true)
	int getOrderIdByBroadcasterId(int id, int broadcasterid);

	@Query(value = "select if(a.addon_channel_list is null or a.addon_channel_list='',0,a.addon_channel_list) as addon_channellist from addonpackage  as a,broadcaster_master as b where a.order_id=:id and a.broadcaster_id=:broadcasterid and a.broadcaster_id=b.id", nativeQuery = true)
	String getchannelist_with_broadcaster(int id, int broadcasterid);

	@Query(value = "select coalesce((select order_id from addonpackage where id=:id),0) as order_id", nativeQuery = true)
	int findOrderidById(int id);

	@Query(nativeQuery = true)
	List<AddonPackage> GetAllCasPackagesByBroadcasterid(int broadcasterId);

	@Query(value = "select broadcaster_id from addonpackage where id=:id", nativeQuery = true)
	int findBroadcasterIdByPackageid(int id);

	@Query(value = "select count(id) as count from addonpackage where broadcaster_id=0 and id=:id", nativeQuery = true)
	int checkisDBO(int id);

	@Query(value = "select addon_channel_list from addonpackage where  addon_package_name like :addonpackagename", nativeQuery = true)
	String addonpackagelist(String addonpackagename);

	@Query(nativeQuery = true)
	List<AddonPackDTO> getAddonPackDetails(String addonlist);

	@Query(nativeQuery = true)
	List<AddonPackDTO> getAddonListByCastype(int castype);

	@Query(value = "select  coalesce(if(right(replace(group_concat(addon_channel_list),',,',','),1)=',',SUBSTRING(replace(group_concat(addon_channel_list),',,',','),1,(LENGTH((replace(group_concat(addon_channel_list),',,',',')))-1)),replace(group_concat(addon_channel_list),',,',',')),'0') as channel_id from addonpackage  where id in  (select reference_id from combo_packages where package_type=1 and package_id in(select package_id from packages where order_id=:orderid))", nativeQuery = true)
	String getComboAddonChannel(int orderid);

	@Query(value = "select coalesce((group_concat(if(addon_channel_list='NULL',0,addon_channel_list))),'0') as  addon_channel_list from addonpackage where order_id in(select reference_id from package_master where type=2 and id in(select package_id from addonpackage_mst where smartcard=:smartcard and expiry_date >now() and is_active=true))", nativeQuery = true)
	String getAddonDetailsBySmartcard(String smartcard);

//	@Query(nativeQuery = true)
//	AddonPackDTO getAddonDetails(int id);
//
//	@Query(nativeQuery = true)
//	List<AddonPackDTO> getAllAddonDetails(String id);
	
	@Query(value = "select coalesce(group_concat(id),'0') as id from addonpackage where is_active=1", nativeQuery = true)
	String getAddonActiveIds();
	
	@Query(value="WITH RECURSIVE split_values AS (SELECT id, addon_package_name,TRIM(SUBSTRING_INDEX(addon_channel_list, ',', 1)) AS addon_channel,SUBSTRING(addon_channel_list, LENGTH(SUBSTRING_INDEX(addon_channel_list, ',', 1)) + 2) AS remaining_channels FROM addonpackage WHERE addon_channel_list IS NOT NULL UNION ALL SELECT id,addon_package_name,TRIM(SUBSTRING_INDEX(remaining_channels, ',', 1)) AS addon_channel, SUBSTRING(remaining_channels, LENGTH(SUBSTRING_INDEX(remaining_channels, ',', 1)) + 2) AS remaining_channels FROM split_values WHERE remaining_channels != '') SELECT group_concat(distinct (id)) as id FROM split_values where find_in_set(addon_channel,:existbouquetchanlist)  ORDER BY id, addon_channel",nativeQuery = true)
	String getAvailableBouquetIds(String existbouquetchanlist);
	
	@Query(value="select coalesce(addon_package_name,'-') as addon_package_name from addonpackage where id=:id",nativeQuery = true)
	String getAddonpacknameByAddonid(int id);

	@Query(value="select*from addonpackage where is_active=true",nativeQuery = true)
	List<AddonPackage>getAddonActiveList();
	
	@Query(value = "select coalesce((select coalesce(order_id,0) as order_id from addonpackage where id=:id),0) as order_id", nativeQuery = true)
	Integer getOrderIdById(int id);
	
	
	@Query(value = "select * from addonpackage where order_id=:orderid and is_active=true", nativeQuery = true)
	AddonPackage getAddonActiveByorderId(int orderid);

	@Query(value="select*from addonpackage order by id",nativeQuery = true)
	List<AddonPackage>getAllAddonList();
	
	
	@Query(value = "select p.id as package_id,p.addon_package_name as package_name ,p.addon_package_rate as package_rate,p.order_id  as order_id,pm.id as packid,pm.cas_type as castype from addonpackage as p left join package_master  as pm on pm.reference_id=p.order_id where p.is_active=true and pm.is_delete=0  and pm.type=2 and pm.cas_type=1 group by p.id,addon_package_name,p.addon_package_rate,p.order_id,pm.id", nativeQuery = true)
	List<Map<String, Object>> getAllAddonpackageList();
	
}
