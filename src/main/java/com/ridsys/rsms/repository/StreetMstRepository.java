package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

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
	Integer getStreetIdByStreetnameAreaid(String streetname, int areaid);

	@Query(value = "SELECT street_mst.*, area_mst.name AS areaname FROM street_mst JOIN  area_mst ON area_mst.id = street_mst.area_id WHERE area_mst.operator_id = :opid LIMIT 1", nativeQuery = true)
	StreetMst getByOpid(int opid);

	@Query(value = "select * from street_mst where area_id=:areaid order by name", nativeQuery = true)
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
	
	@Query(value="select id from street_mst where area_id=:areaid limit 1",nativeQuery = true)
	Integer getStreetId(int areaid);
	
	@Query(nativeQuery = true)
	List<StreetDTO> getAllStreetListByOpidAreaid(int operatorid,int areaid);
	
	@Query(value="select count(sa.smartcard) as activecount from subscriber_mst sm join subscriber_accounts sa on sa.sub_id=sm.id join area_mst as ar on ar.id=sm.area_id join operator as op on op.operator_id=sm.operator_id join street_mst as st on st.id=sm.street_id where  sm.operator_id=:operatorid and op.operator_id=ar.operator_id and  sm.area_id=:areaid and st.area_id=ar.id and sa.status=:status and st.id=:streetid group by st.id",nativeQuery = true)
	Integer getActiveOrDeactiveCountByopAreaStrAndStatus(int operatorid,int areaid,int streetid,int status);
	
	@Query(value = "select coalesce((select coalesce(id,0) as id from street_mst where  area_id=:areaid limit 1),0) as id", nativeQuery = true)
	Integer getStreetIdByAreaid(int areaid);
	
	@Query(value="select area_mst.name as areaname,street_mst.id as id,street_mst.area_id as areaid ,street_mst.name as streetname,street_mst.is_active as isactive,street_mst.is_delete as isdelete,if(street_mst.is_delete,'Deactive','Active') as statusdisplay from street_mst join area_mst on area_mst.id=street_mst.area_id where area_mst.operator_id=:operatorid and  street_mst.is_delete=false",nativeQuery = true)
	List<Map<String, Object>> getAllStreetByOpid(int operatorid);
	
	@Query(value="select coalesce((select coalesce(name,'-') as name from street_mst where id=:id),'-') as name",nativeQuery = true)
	String getStreetNameByid(int id);
}
