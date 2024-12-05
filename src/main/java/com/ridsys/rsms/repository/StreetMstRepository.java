package com.ridsys.rsms.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.StreetDTO;
import com.ridsys.rsms.models.StreetMst;

@Repository
public interface StreetMstRepository extends JpaRepository<StreetMst, Integer> {
	@Query(value = "select id from street_mst where name=:streetname and area_id=:areaid", nativeQuery = true)
	int getStreetIdByStreetnameAreaid(String streetname, int areaid);

	@Query(value = "SELECT street_mst.*, area_mst.name AS areaname FROM street_mst JOIN  area_mst ON area_mst.id = street_mst.area_id WHERE area_mst.operator_id = :opid LIMIT 1", nativeQuery = true)
	StreetMst getByOpid(int opid);

	@Query(value = "select * from street_mst where area_id=:areaid order by id", nativeQuery = true)
	List<StreetMst> getallByAreaid(int areaid);

	@Query(nativeQuery = true)
	List<StreetDTO> getAllStreetListByAreaId(int areaid);
	
	@Query(nativeQuery = true)
	List<StreetDTO>getAllStreetList();

	@Query(value = "select count(*) as count from street_mst where name=:name and area_id=:areaid", nativeQuery = true)
	int existsByName(String name, int areaid);
	
	@Query(value="select count(*) as count from street_mst where name=:name and area_id=:areaid and id!=:id",nativeQuery = true)
	int checkName(String name,Integer areaid,int id);
	
	@Query(nativeQuery = true)
	StreetDTO getStreetById(int id);
	
	@Modifying
	@Transactional
	@Query(value="update street_mst set is_delete=:isdelete where id=:id",nativeQuery = true)
	Integer updateIsdelete(int id,boolean isdelete);
}
