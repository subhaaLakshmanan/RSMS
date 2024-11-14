package com.ridsys.rsms.repository;

import java.util.List;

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
	
	@Query(nativeQuery = true)
	List<PermissionMaster>getAvailablePermissionMasterByPermissionList(String permissionlist);
}
