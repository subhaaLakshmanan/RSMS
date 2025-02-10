package com.ridsys.rsms.repository;

import java.util.List;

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

	@Query(value = "select new_reference_id as channellist from combopackage_update_history where package_id=:packageid and product_type=:producttype and package_type=:packagetype ", nativeQuery = true)
	String getaddonchannellist(int packagetype, int producttype, int packageid);

	@Query(value = "SELECT count(id) as count FROM combopackage_update_history WHERE id IN (SELECT MAX(id) FROM combopackage_update_history  WHERE package_type=:packagetype and DATE(log_date) <=:pdate GROUP BY package_id, product_type) AND (REPLACE(CONCAT(CONCAT(',',new_reference_id),','),' ','')) like :id AND package_type =:packagetype AND DATE(log_date) <=:pdate", nativeQuery = true)
	int getCountByCombopackage(String id, String pdate, int packagetype);
}
