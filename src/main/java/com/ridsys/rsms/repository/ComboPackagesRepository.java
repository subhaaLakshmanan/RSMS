package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.ComboPackages;

import jakarta.transaction.Transactional;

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
}
