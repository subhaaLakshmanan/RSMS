package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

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

//	@Query(value = "select package_id,package_name,package_logo,package_desc,channel_list,package_rate,isactive,created_date,if(mso_id is null,0,mso_id) as mso_id,order_id,isoperator,updated_date,if(disply_order is null,0,disply_order) as disply_order,operator_list,is_fta from packages where isactive=true order by package_name", nativeQuery = true)
//	List<Packages> getallactivelist();
//	

//	@Query(value = "select p.package_id,p.package_name,p.package_logo,p.package_desc,p.channel_list,p.package_rate,p.isactive,p.created_date,if(p.mso_id is null,0,p.mso_id) as mso_id,p.order_id,p.isoperator,p.updated_date,if(p.disply_order is null,0,p.disply_order) as disply_order,p.operator_list,p.is_fta,coalesce(lcm.is_percentage,false) as ispercentage,coalesce(lcm.commission_value,0.00) as customeramount from packages p left join lco_commission_master lcm on lcm.product_id=p.order_id  where p.isactive=true and lcm.product_type=1 and lcm.lco_group_id=1 and lcm.isDistributor=false  order by p.package_name", nativeQuery = true)
//	List<Packages> getallactivelist();

	@Query(nativeQuery = true)
	List<Packages> getallactivelist();

	@Query(value = "select p.package_id,p.package_name,p.package_logo,p.package_desc,p.channel_list,p.package_rate,p.isactive,p.created_date,if(p.mso_id is null,0,p.mso_id) as mso_id,p.order_id,p.isoperator,p.updated_date,if(p.disply_order is null,0,p.disply_order) as disply_order,p.operator_list,p.is_fta,coalesce(lcm.is_percentage,false) as ispercentage,coalesce(lcm.commission_value,0.00) as customeramount from packages p left join lco_commission_master lcm on lcm.product_id=p.order_id  where p.isactive=true and lcm.product_type=1 and lcm.lco_group_id=1 and lcm.isDistributor=false and find_in_set(p.package_id,:productlist) order by p.package_name", nativeQuery = true)
	List<Packages> getallBaseListForOperator(String productlist);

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

	@Query(value = "select coalesce((select order_id from packages where package_id=:packageid),0) as orderid", nativeQuery = true)
	int findOrderidByPackageid(int packageid);

	@Query(nativeQuery = true)
	PackagesDTO getPackageDetailsById(int packageid);

	@Query(nativeQuery = true)
	List<PackagesDTO> getBaselistByCastype(int castype);

	@Query(value = "select channel_list from packages where package_name=:productname", nativeQuery = true)
	String channellist(String productname);

	@Query(nativeQuery = true, value = "select group_concat(channel_list) from packages where find_in_set(package_id,:ids)")
	String getAvailableChanelistByPackageId(String ids);

	@Query(nativeQuery = true, value = "WITH RECURSIVE split_values AS (SELECT package_id, package_name,TRIM(SUBSTRING_INDEX(channel_list, ',', 1)) AS channel,SUBSTRING(channel_list, LENGTH(SUBSTRING_INDEX(channel_list, ',', 1)) + 2) AS remaining_channels FROM packages WHERE channel_list IS NOT NULL UNION ALL SELECT package_id,package_name,TRIM(SUBSTRING_INDEX(remaining_channels, ',', 1)) AS channel, SUBSTRING(remaining_channels, LENGTH(SUBSTRING_INDEX(remaining_channels, ',', 1)) + 2) AS remaining_channels FROM split_values WHERE remaining_channels != '') SELECT group_concat(distinct(package_name)) as packagename FROM split_values where find_in_set(package_id,:existpackid) and find_in_set(channel,:newchanlist)  ORDER BY package_id, channel")
	String getAvailablePackagename(String existpackid, String newchanlist);

	@Query(nativeQuery = true, value = "select  group_concat(package_name) as package_name from packages where find_in_set(package_id,:packageid)")
	String getPackagenameByPackageid(String packageid);

	@Query(value = "select * from packages where find_in_set(package_id,:packageid) and isactive=true order by package_name", nativeQuery = true)
	List<Packages> getOpPackageList(String packageid);

	@Query(value = "select p.package_id as package_id,p.package_name as package_name ,p.package_rate as package_rate,p.order_id  as order_id,pm.id as packid,pm.cas_type as castype from packages as p left join package_master  as pm on pm.reference_id=p.order_id where p.isactive=true and pm.is_delete=0  and pm.type=1 and pm.cas_type=1 group by p.package_id,package_name,p.package_rate,p.order_id,pm.id", nativeQuery = true)
	List<Map<String, Object>> getAllPackageList();
	
	@Query(value="select coalesce(package_name,'-') as package_name from packages where package_id=:packageid",nativeQuery = true)
	String getPackagenameByPackid(int packageid);
	
	@Query(value="select*from packages where isactive=true",nativeQuery = true)
	List<Packages>getActivePackList();
	
	@Query(value = "select * from packages p join package_master pm on pm.reference_id=p.order_id where find_in_set(p.package_id,:packageid) and p.isactive=true and pm.type=1 and pm.cas_type=1 and pm.is_delete=false and pm.is_active=true order by package_name", nativeQuery = true)
	List<Packages> getOperatorPackageList(String packageid);
	
	@Query(value = "select coalesce(order_id,0) as order_id from packages where package_id=:packageid", nativeQuery = true)
	Integer getOrderidByPackid(int packageid);
	
	@Query(value = "select * from packages where order_id=:orderid and isactive=true", nativeQuery = true)
	Packages getPackageActiveByOrderid(int orderid);

	@Query(value="select*from packages order by package_id",nativeQuery = true)
	List<Packages>getAllPackList();
	
	
}
