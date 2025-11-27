package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.PermissionMaster;
@Repository
public interface PermissionMasterRepository extends JpaRepository<PermissionMaster, Integer>{

	@Query(nativeQuery = true)
	List<PermissionMaster>getAllPermissionMasters();
	
	@Query(nativeQuery = true)
	List<PermissionMaster>getNotAvailablePermissionMasterByPermissionList(String permissionlist);
	
//	@Query(nativeQuery = true)
//	List<PermissionMaster>getAvailablePermissionMasterByPermissionList(String permissionlist);
	
	@Query(nativeQuery = true)
	List<PermissionMaster>getAvailablePermissionMasterByPermissionList(List<Integer> permissionlist);
	
	@Query(nativeQuery = true)
	List<PermissionMaster>getAvailablePermissionNamesByPermissionList(List<Integer> permissionlist);
	
	@Query(value="SELECT GROUP_CONCAT(id) FROM permission_master WHERE id IN :permission AND id NOT IN :removepermission",nativeQuery = true)
	String getPermissionByRemovepermission(List<Integer>permission,List<Integer> removepermission);
	
//	@Query(value="select id,operation_name from permission_master where find_in_set(id,:permission) order by id",nativeQuery = true)
//	List<Map<String, Object>> getPermissionNameByIdList(String permission);
	
}
