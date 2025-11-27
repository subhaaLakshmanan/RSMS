package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.ComboPackages;

import javax.transaction.Transactional;

@Repository
public interface ComboPackagesRepository extends JpaRepository<ComboPackages, Integer> {
	@Query(value = "select*from combo_packages where package_id=:packageid", nativeQuery = true)
	List<ComboPackages> getlistbypackageid(int packageid);

	@Query(value = "select if(group_concat(reference_id) is null or group_concat(reference_id)='',0,group_concat(reference_id)) as list from  combo_packages where package_id=:packageid and product_type=:producttype and package_type=:packagetype", nativeQuery = true)
	String getByPackIdType(int packageid, int producttype, int packagetype);

	@Query(value = "select * from combo_packages where product_type=:producttype and package_id=:packageid", nativeQuery = true)
	List<ComboPackages> getListByPackId(int packageid, int producttype);

	@Query(value = "select count(id) as count from combo_packages where package_type=:packagetype and product_type=:producttype and package_id=:packageid", nativeQuery = true)
	int getcombocount(int packagetype, int producttype, int packageid);

	@Modifying
	@Transactional
	@Query(value = "delete from combo_packages where package_type=:packagetype and product_type=:producttype and package_id=:packageid", nativeQuery = true)
	int deletealldata(int packagetype, int producttype, int packageid);

	@Query(value = "SELECT COALESCE(GROUP_CONCAT(reference_id), '0') AS reference_id FROM combo_packages WHERE package_type = 2 AND product_type = 1 AND find_in_set(reference_id,:channellist)", nativeQuery = true)
	String getChannellistwiseReference_id(String channellist);
	
	@Query(value = "select count(package_id) as total from combo_packages where package_id=:packageid and package_type = :packagetype", nativeQuery = true)
	int getComboCountByPackidPackagetype(int packagetype,  int packageid);
	
	@Query(nativeQuery = true,value="select group_concat(package_id) from combo_packages where reference_id=:id and package_type=:packagetype and product_type=:producttype")
	String getAvailablePackageByAddonidPackagetypeProducttype(int id,int packagetype,int producttype);
	
	
	@Query(value = "select * from combo_packages where product_type=:producttype and package_id=:packageid and package_type=:packagetype", nativeQuery = true)
	List<ComboPackages> getListByPackIdPackageType(int packageid, int producttype,int packagetype);
	
	@Query(nativeQuery = true,value="select group_concat(package_id) from combo_packages where find_in_set(package_id,:packageid) and find_in_set(reference_id,:id) and package_type=:packagetype and product_type=:producttype")
	String getAvailablePackageByAddonidPackagetypeProducttypeReferenceId(String id,int packagetype,int producttype,String packageid);
	
	@Query(value = "select count(id) as count from combo_packages where package_type=:packagetype and product_type=:producttype and reference_id=:packageid", nativeQuery = true)
	int getComboCountByReferenceid(int packagetype, int producttype, int packageid);
	
//	@Query(value = "select * from combo_packages where product_type=:producttype and package_id=:packageid and reference_id=:id", nativeQuery = true)
//	List<ComboPackages> GetAllBaseId(int packageid, int producttype,int id);
	@Query(value = "select * from combo_packages where product_type=:producttype and package_type=:packagetype and reference_id=:packageid", nativeQuery = true)
	List<ComboPackages> GetAllBaseId(int packageid, int producttype,int packagetype);
	
	@Query(value = "select group_concat(reference_id) as referenceid from combo_packages where product_type=:producttype and package_id=:packageid and package_type=:packagetype", nativeQuery = true)
	String getPackIdByPackidPackagetypeProducttype(int packageid, int producttype,int packagetype);
	
	
	@Query(value = "select if(group_concat(package_id) is null or group_concat(package_id)='',0,group_concat(package_id)) as list from  combo_packages where reference_id=:packageid and product_type=:producttype and package_type=:packagetype", nativeQuery = true)
	String getExistingBouquetId(int packageid,int producttype, int packagetype);
	
	@Query(value="select group_concat(reference_id) as referenceid from combo_packages where  package_type=:packagetype and find_in_set(package_id,:packageid)  and product_type=:producttype",nativeQuery = true)
	String getExistingReferenceid(int packagetype,int producttype,String packageid);
	
	@Query(value=" select group_concat(reference_id) as referenceid from combo_packages where find_in_set(reference_id,:existpack) and package_type=:packagetype and find_in_set(package_id,:packageid)  and product_type=:producttype",nativeQuery = true)
	String getExistingRefeenceidNotinPackageid(String packageid,int packagetype,int producttype,String existpack);
	
	@Query(nativeQuery = true,value="select group_concat(package_id) from combo_packages where find_in_set(package_id,:packageid)  and package_type=:packagetype and product_type=:producttype")
	String getAvailablePackageByAddonidPackagetypeProducttype(int packagetype,int producttype,String packageid);
	
	@Query(value = "select if(group_concat(package_id) is null or group_concat(package_id)='',0,group_concat(package_id)) as list from  combo_packages where find_in_set(reference_id,:packageid) and product_type=:producttype and package_type=:packagetype", nativeQuery = true)
	String getExistingBouquetIds(String packageid,int producttype, int packagetype);
	
	@Query(value="select group_concat(reference_id) as referenceid from combo_packages where  package_type=:packagetype and find_in_set(package_id,:packageid)  and product_type=:producttype and reference_id!=:addonid",nativeQuery = true)
	String getExistingReferenceid(int packagetype,int producttype,String packageid,int addonid);
	
	@Query(value="select coalesce(group_concat(reference_id),0) as reference_id from combo_packages where product_type=1 and package_id=:packageid",nativeQuery = true)
	String getCombopackList(int packageid);
	
}
