package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.LcoGroupDTO;
import com.ridsys.rsms.models.LcoGroupMaster;


@Repository
public interface LcoGroupMasterRepository  extends JpaRepository<LcoGroupMaster, Integer>{
	
	 @Query(value="SELECT id FROM lco_group_master  WHERE group_name =:name", nativeQuery = true)
     Integer findIdByIdGroupName(String name);
	 	
	 @Query(value="SELECT id FROM lco_group_master limit 1", nativeQuery = true)
	 Integer getOneGroupId();
	 
	 @Query(value="SELECT id FROM lco_group_master where group_name like '%SHARE PAID%'", nativeQuery = true)
	 Integer findIdByIdSharepaid();
	 
	 @Query(value="select*from lco_group_master where is_active=true",nativeQuery = true)
	 List<LcoGroupMaster>getAllLcoGroupMasterList();
	 
	 @Query(nativeQuery = true)
	 List<LcoGroupDTO>getLcoGroupList();
	 
	 @Query(value="select count(*) as count from lco_group_master where group_name=:groupname",nativeQuery = true)
	 int getCountByGroupName(String groupname);
	 
	 @Query(nativeQuery = true)
	 List<LcoGroupDTO>getMembershipCount();
	 
	 @Query(value="select*from lco_group_master where is_active=true and id!=:lcogroupid",nativeQuery = true)
	 List<LcoGroupMaster>getAllLcoGroupMasterListNotinLcogroupid(int lcogroupid);
	 
	 
	 
	 
}

