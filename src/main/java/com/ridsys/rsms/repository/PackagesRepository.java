package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.PackagesDTO;
import com.ridsys.rsms.models.Packages;

import javax.transaction.Transactional;

@Repository
public interface PackagesRepository extends JpaRepository<Packages, Integer> {

	@Query(value = "select count(*) from packages where order_id=:orderid", nativeQuery = true)
	int getcountbyorderid(int orderid);

	@Query(value = "select count(*) from packages where order_id=:orderid and package_id!=:packageid", nativeQuery = true)
	int getcountbyorderidAndId(int orderid, int packageid);

	@Query(value = "select count(*) from packages where package_name=:packagename", nativeQuery = true)
	int getcountbypackname(String packagename);

	@Query(value = "select count(*) from packages where package_name=:packagename and package_id!=:packageid", nativeQuery = true)
	int getcountbypacknameAndId(String packagename, int packageid);

	@Query(value = "select package_id from packages order by package_id desc limit 1", nativeQuery = true)
	int getlastpackid();

	@Query(value = "update packages set package_logo=:packlogo where package_id=:id", nativeQuery = true)
	boolean updatepacklogo(String packlogo, int id);

	@Query(value = "select package_id,package_name,package_logo,package_desc,channel_list,package_rate,isactive,created_date,if(mso_id is null,0,mso_id) as mso_id,order_id,isoperator,updated_date,if(disply_order is null,0,disply_order) as disply_order,operator_list,is_fta from packages where isactive=true order by package_name", nativeQuery = true)
	List<Packages> getallactivelist();

	@Query(value = "select * from packages where package_id=:packageid", nativeQuery = true)
	Packages getById(int packageid);

	@Query(value = "select * from packages where package_name like :packagename", nativeQuery = true)
	Packages getPackagesByPackagename(String packagename);

	@Query(value = "select count(*) from packages where package_name=:packagename and package_id!=:packageid", nativeQuery = true)
	int getcountbypacknameId(String packagename, int packageid);

	@Query(value = "select * from packages where order_id=:orderid", nativeQuery = true)
	Packages getByOrderid(int orderid);

	@Query(value = "select max(package_id) as max from packages", nativeQuery = true)
	int getmaxPackid();

	@Query(value = "select * from packages where package_id=:packageid", nativeQuery = true)
	List<Packages> getBypackageid(int packageid);

	@Modifying
	@Transactional
	@Query(value = "update packages set channel_list=:alllist,updated_date = now() where package_id =:packageid", nativeQuery = true)
	int updatechannellist(String alllist, int packageid);

	int findPackageIdByOrderid(int orderId);

	Packages findByOrderid(int orderId);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getBaseListByType(int type);

	@Query(nativeQuery = true)
	String getOperatorListByProductid(int productid);

	@Modifying
	@Transactional
	@Query(value = "update packages set operator_list=:oplist where package_id=:productid", nativeQuery = true)
	int updatePackageoplist(int productid, String oplist);

	@Query(value = "SELECT COALESCE(GROUP_CONCAT(package_id), '0') AS id FROM packages", nativeQuery = true)
	String getPackageIds();

	@Query(value = "SELECT COALESCE(GROUP_CONCAT(package_id), '0') AS id FROM packages where operator_list not like :operatorid", nativeQuery = true)
	String getPackageIdByOperatorid(String operatorid);

	@Modifying
	@Transactional
	@Query(value = "update packages set order_id=:orderid,updated_date = now() where order_id =:packageid", nativeQuery = true)
	int updateOrderid(int orderid, int packageid);

	@Query(value = "select order_id from packages where package_id=:packageid", nativeQuery = true)
	int findOrderidByPackageid(int packageid);

	@Query(nativeQuery = true)
	PackagesDTO getPackageDetailsById(int packageid);

	@Query(nativeQuery = true)
	List<PackagesDTO> getBaselistByCastype(int castype);

	@Query(value = "select channel_list from packages where package_name=:productname", nativeQuery = true)
	String channellist(String productname);
	
	@Query(nativeQuery = true,value="select group_concat(channel_list) from packages where find_in_set(package_id,:ids)")
	String getAvailableChanelistByPackageId(String ids);
	
	@Query(nativeQuery = true,value = "WITH RECURSIVE split_values AS (SELECT package_id, package_name,TRIM(SUBSTRING_INDEX(channel_list, ',', 1)) AS channel,SUBSTRING(channel_list, LENGTH(SUBSTRING_INDEX(channel_list, ',', 1)) + 2) AS remaining_channels FROM packages WHERE channel_list IS NOT NULL UNION ALL SELECT package_id,package_name,TRIM(SUBSTRING_INDEX(remaining_channels, ',', 1)) AS channel, SUBSTRING(remaining_channels, LENGTH(SUBSTRING_INDEX(remaining_channels, ',', 1)) + 2) AS remaining_channels FROM split_values WHERE remaining_channels != '') SELECT group_concat(distinct(package_name)) as packagename FROM split_values where find_in_set(package_id,:existpackid) and find_in_set(channel,:newchanlist)  ORDER BY package_id, channel")
	String getAvailablePackagename(String existpackid,String newchanlist);
	
	@Query(nativeQuery = true,value="select  group_concat(package_name) as package_name from packages where find_in_set(package_id,:packageid)")
	String getPackagenameByPackageid(String packageid);
}
