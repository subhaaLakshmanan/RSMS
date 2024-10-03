package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AreaMstDTO;
import com.ridsys.rsms.models.AreaMst;

@Repository
public interface AreaMstRepository extends JpaRepository<AreaMst, Integer> {
	@Query(value = "select*from area_mst where is_delete=:isdelete", nativeQuery = true)
	List<AreaMst> getallactiveArea(boolean isdelete);

	@Query(value = "select id from area_mst where name=:areaname and operator_id=:opid", nativeQuery = true)
	int getAreaidByArenameOpid(String areaname, int opid);

	@Query(value = "select * from area_mst where operator_id=:operatorid and is_delete=false and is_active=true order by name", nativeQuery = true)
	List<AreaMst> getAllByOperatorid(int operatorid);

	@Query(nativeQuery = true)
	List<AreaMstDTO> getAllAreaListByOperatorId(int opid);

	Boolean existsByName(String name);

	@Query(value = "select count(*) as count from area_mst where name=:name and id!=:id", nativeQuery = true)
	int CheckName(String name, int id);

	@Query(nativeQuery = true)
	AreaMstDTO getAreaById(int id);
}
