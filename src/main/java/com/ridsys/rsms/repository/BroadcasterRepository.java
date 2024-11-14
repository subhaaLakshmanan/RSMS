package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ridsys.rsms.models.Broadcaster;

import javax.transaction.Transactional;

public interface BroadcasterRepository extends JpaRepository<Broadcaster, Integer> {

	Boolean existsByBroadcastername(String name);

	@Query(value = "select count(*) as count from broadcaster_master where id=:id", nativeQuery = true)
	int existsById(int id);

	@Query(value = "select id from broadcaster_master where broadcaster_name like :broadcastername", nativeQuery = true)
	int getidbybroadcastername(String broadcastername);

	@Query(value = "select if(count(isactive)=0,'true','false') as value from broadcaster_master where broadcaster_name=:broadcastername and id!=:id", nativeQuery = true)
	boolean checkbroadcasternameId(String broadcastername, int id);

	@Query(value = "select id,broadcaster_name,isactive,if(mso_id is null,0,mso_id) as mso_id,created_date,updated_date from broadcaster_master where isactive=true order by id desc", nativeQuery = true)
	List<Broadcaster> getallactivelist();

	@Query(value = "select id,broadcaster_name,isactive,if(isactive is true,'Active','Deactive') as statusdisplay,if(mso_id is null,0,mso_id) as mso_id,created_date,updated_date from broadcaster_master order by id desc", nativeQuery = true)
	List<Broadcaster> getall();

	@Query(value = "update broadcaster_master set broadcaster_name=:broadcastername, isactive=:isactive,updated_date=:date,mso_id=0 where id=:id", nativeQuery = true)
	void updatebroadcaster(String broadcastername, boolean isactive, int id, String date);

	@Query(value = "update broadcaster_master set isactive=:isactive,updated_date=now(),mso_id=0 where id=:id", nativeQuery = true)
	void updateIsactive(boolean isactive, int id);
}
