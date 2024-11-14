package com.ridsys.rsms.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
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

	@Query(nativeQuery = true)
	List<AreaMstDTO> getAllAreaList();

	Boolean existsByName(String name);

	@Query(value = "select count(*) as count from area_mst where name=:name and id!=:id", nativeQuery = true)
	int CheckName(String name, int id);

	@Query(nativeQuery = true)
	AreaMstDTO getAreaById(int id);

	@Query(value = "select group_concat(id) as area_id from area_mst where operator_id=:operatorid", nativeQuery = true)
	String getAreaIdByOperatorId(int operatorid);

	@Query(nativeQuery = true)
	List<AreaMstDTO> getAreaListbyOperatorIdArealistNot(int operatorid, String arealist);

	@Query(nativeQuery = true)
	List<AreaMstDTO> getAreaListbyOperatorId(int operatorid);

	@Query(nativeQuery = true)
	List<AreaMstDTO> getAreaListbyOperatorIdArealistIn(int operatorid, String arealist);
	
	@Modifying
	@Transactional
	@Query(value="update area_mst set is_delete = :isdelete where id=:id",nativeQuery = true)
	Integer updateIsdelete(boolean isdelete,int id);
	
	@Query(value = "select count(*) as count from area_mst where name=:name and operator_id=:operatorid", nativeQuery = true)
	int CheckNameByAreaNameOperatorId(String name, int operatorid);
	
	@Query(value = "select count(*) as count from area_mst where name=:name and operator_id=:operatorid and id!=:id", nativeQuery = true)
	int CheckNameByAreaNameOperatorIdAndId(String name, int id,int operatorid);

}
