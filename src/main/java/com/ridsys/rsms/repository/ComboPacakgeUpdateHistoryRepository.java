package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.ComboPackages;
import com.ridsys.rsms.models.channel;

import javax.transaction.Transactional;

import com.ridsys.rsms.DTO.AddonPackageDTO;
import com.ridsys.rsms.DTO.ChannelComboDTO;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.ComboPackageModificationDTO;
import com.ridsys.rsms.models.AddonPackage;
import com.ridsys.rsms.models.AddonPackageUpdateHistory;
import com.ridsys.rsms.models.ComboPackageUpdateHistory;

@Repository
public interface ComboPacakgeUpdateHistoryRepository extends JpaRepository<ComboPackageUpdateHistory, Integer> {
	@Query(value = "select count(id) as count from combopackage_update_history where package_id=:packageid and product_type=:producttype and package_type=:packagetype and date(log_date)=date(now())", nativeQuery = true)
	int getcountbyPackProPackid(int packagetype, int producttype, int packageid);

	@Query(value = "select count(id) as count from combopackage_update_history where package_id=:packageid and product_type=:producttype and package_type=:packagetype", nativeQuery = true)
	int getallcount(int packagetype, int producttype, int packageid);

	@Query(value = "select max(id) as id from combopackage_update_history where package_id=:packageid and product_type=:producttype and package_type=:packagetype and date(log_date)=date(now())", nativeQuery = true)
	int getlastid(int packagetype, int producttype, int packageid);

	@Modifying
	@Transactional
	@Query(value = "update combopackage_update_history set new_reference_id =:referenceid,package_name=:packagename where id =:id", nativeQuery = true)
	int updateref(String referenceid, String packagename, int id);

	@Query(value = "select count(id) as count from combopackage_update_history where package_id=:packageid and product_type=:producttype and package_type=:packagetype and date(log_date)=date(now()) and (old_reference_id='NULL' or old_reference_id='0') and (new_reference_id='NULL' or new_reference_id='0')", nativeQuery = true)
	int getemptycount(int packagetype, int producttype, int packageid);

	@Modifying
	@Transactional
	@Query(value = "delete from combopackage_update_history where id=:id", nativeQuery = true)
	Integer deletelastid(int id);

	@Query(nativeQuery = true)
	List<ComboPackageModificationDTO> getComboModifcationReport();

	@Query(nativeQuery = true)
	List<AddonPackageDTO> getAddonpackageByPackageidProductype(int packageid, int producttype);

	@Query(nativeQuery = true)
	List<ChannelComboDTO> getChannelsByPackageidProducttype(int packageid, int producttype);

	@Query(nativeQuery = true)
	List<ComboPackageModificationDTO> GetAllPackageIdbyReferenceId(String id, String pdate, int packagetype);

	@Query(value = "select coalesce(new_reference_id,'0') as channellist from combopackage_update_history where package_id=:packageid and product_type=:producttype and package_type=:packagetype ", nativeQuery = true)
	String getaddonchannellist(int packagetype, int producttype, int packageid);

	@Query(value = "SELECT count(id) as count FROM combopackage_update_history WHERE id IN (SELECT MAX(id) FROM combopackage_update_history  WHERE package_type=:packagetype and DATE(log_date) <=:pdate GROUP BY package_id, product_type) AND (REPLACE(CONCAT(CONCAT(',',new_reference_id),','),' ','')) like :id AND package_type =:packagetype AND DATE(log_date) <=:pdate", nativeQuery = true)
	int getCountByCombopackage(String id, String pdate, int packagetype);
	
	@Query(value="SELECT cuh.package_id AS packageid,UPPER(cuh.package_name) AS packagename, cuh.package_type AS packagetype, UPPER(cuh.type) AS type,cuh.product_type AS producttype,COALESCE(cuh.old_reference_id, '-') AS oldreferenceid, COALESCE(cuh.new_reference_id, '-') AS newreferenceid,DATE_FORMAT(cuh.log_date, '%d-%m-%Y %H:%i:%s') AS logdate,IF(cuh.product_type = 1, 'BASE PACKAGE', 'ADDON PACKAGE') AS packagetypedisplay,coalesce( (CASE WHEN cuh.package_type = 1 THEN(SELECT CASE  WHEN IFNULL(cuh.old_reference_id, '') = '' THEN 'No Packages' ELSE GROUP_CONCAT(CONCAT(ap.addon_package_name, '-', ap.order_id)) END  FROM addonpackage ap WHERE FIND_IN_SET(ap.id, TRIM(TRAILING ',' FROM IFNULL(cuh.old_reference_id, ''))) > 0) ELSE (SELECT CASE WHEN IFNULL(cuh.old_reference_id, '') = '' THEN 'No Channels' ELSE GROUP_CONCAT(CONCAT(c.channel_name, '-', c.product_id)) END FROM channel c WHERE FIND_IN_SET(c.channel_id, TRIM(TRAILING ',' FROM IFNULL(cuh.old_reference_id, ''))) > 0) END),'-') AS oldreferencename,coalesce( (CASE WHEN cuh.package_type = 1 THEN(SELECT CASE  WHEN IFNULL(cuh.new_reference_id, '') = '' THEN 'No Packages' ELSE GROUP_CONCAT(CONCAT(ap.addon_package_name, '-', ap.order_id)) END  FROM addonpackage ap WHERE FIND_IN_SET(ap.id, TRIM(TRAILING ',' FROM IFNULL(cuh.new_reference_id, ''))) > 0) ELSE (SELECT CASE WHEN IFNULL(cuh.new_reference_id, '') = '' THEN 'No Channels' ELSE GROUP_CONCAT(CONCAT(c.channel_name, '-', c.product_id)) END FROM channel c WHERE FIND_IN_SET(c.channel_id, TRIM(TRAILING ',' FROM IFNULL(cuh.new_reference_id, ''))) > 0) END),'-') AS newreferencename FROM combopackage_update_history cuh WHERE DATE(cuh.log_date) BETWEEN :fromdate AND :todate and cuh.package_id=:packageid",nativeQuery = true)
	List<Map<String, Object>>getComboUpdateHistoryByFromdateTodatePackid(String fromdate,String todate,int packageid);
	
	@Query(value="SELECT cuh.package_id AS packageid,UPPER(cuh.package_name) AS packagename, cuh.package_type AS packagetype, UPPER(cuh.type) AS type,cuh.product_type AS producttype,COALESCE(cuh.old_reference_id, '-') AS oldreferenceid, COALESCE(cuh.new_reference_id, '-') AS newreferenceid,DATE_FORMAT(cuh.log_date, '%d-%m-%Y %H:%i:%s') AS logdate,IF(cuh.product_type = 1, 'BASE PACKAGE', 'ADDON PACKAGE') AS packagetypedisplay,coalesce( (CASE WHEN cuh.package_type = 1 THEN(SELECT CASE  WHEN IFNULL(cuh.old_reference_id, '') = '' THEN 'No Packages' ELSE GROUP_CONCAT(CONCAT(ap.addon_package_name, '-', ap.order_id)) END  FROM addonpackage ap WHERE FIND_IN_SET(ap.id, TRIM(TRAILING ',' FROM IFNULL(cuh.old_reference_id, ''))) > 0) ELSE (SELECT CASE WHEN IFNULL(cuh.old_reference_id, '') = '' THEN 'No Channels' ELSE GROUP_CONCAT(CONCAT(c.channel_name, '-', c.product_id)) END FROM channel c WHERE FIND_IN_SET(c.channel_id, TRIM(TRAILING ',' FROM IFNULL(cuh.old_reference_id, ''))) > 0) END),'-') AS oldreferencename,coalesce( (CASE WHEN cuh.package_type = 1 THEN(SELECT CASE  WHEN IFNULL(cuh.new_reference_id, '') = '' THEN 'No Packages' ELSE GROUP_CONCAT(CONCAT(ap.addon_package_name, '-', ap.order_id)) END  FROM addonpackage ap WHERE FIND_IN_SET(ap.id, TRIM(TRAILING ',' FROM IFNULL(cuh.new_reference_id, ''))) > 0) ELSE (SELECT CASE WHEN IFNULL(cuh.new_reference_id, '') = '' THEN 'No Channels' ELSE GROUP_CONCAT(CONCAT(c.channel_name, '-', c.product_id)) END FROM channel c WHERE FIND_IN_SET(c.channel_id, TRIM(TRAILING ',' FROM IFNULL(cuh.new_reference_id, ''))) > 0) END),'-') AS newreferencename FROM combopackage_update_history cuh WHERE DATE(cuh.log_date) BETWEEN :fromdate AND :todate",nativeQuery = true)
	List<Map<String, Object>>getComboUpdateHistoryByFromdateTodate(String fromdate,String todate);
	
	@Query(value = "SELECT COUNT(id) AS count FROM combopackage_update_history WHERE package_type = :packagetype AND REPLACE(CONCAT(',', new_reference_id, ','), ' ', '') LIKE :id AND YEAR(log_date) = YEAR(now())", nativeQuery = true)
	int getCountByChannelId(String id,int packagetype);
	
	@Query(nativeQuery = true)
	List<ComboPackageModificationDTO> GetAllCombolist(String id,int packagetype);
	
	@Query(value = "select count(*) as count from combopackage_update_history where (new_reference_id is null or replace(concat(',', new_reference_id, ','), ' ','') not like :id) and package_type=:packagetype and (old_reference_id is not null and replace(concat(',', old_reference_id,','), ' ', '') like :id) and date(log_date)>=:date and package_id=:packageid", nativeQuery = true)
	int getRemoveCountByChannelId(String id,int packagetype,String date,int packageid);
	
	@Query(value="select date(log_date) as log_date from combopackage_update_history where (concat(',', new_reference_id, ',') not like :channelid or new_reference_id is null) and package_id =:packageid and package_type = :packagetype and (concat(',', old_reference_id, ',') like :channelid and old_reference_id is not null) and date(log_date) >= :date limit 1",nativeQuery = true)
	String getRemoveDate(String channelid,int packagetype,int packageid,String date);
	
}
