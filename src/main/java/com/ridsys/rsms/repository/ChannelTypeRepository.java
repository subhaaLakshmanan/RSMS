package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ridsys.rsms.models.ChannelTypeMaster;

import jakarta.transaction.Transactional;

public interface ChannelTypeRepository extends JpaRepository<ChannelTypeMaster, Integer> {
	Boolean existsByName(String name);

	@Query(value = "select id from channel_type_master where channel_type_name=:channeltypename", nativeQuery = true)
	int getidbychanneltypename(String channeltypename);

	@Query(value = "select if(count(id)=0,'true','false') as count from channel_type_master where channel_type_name=:channeltypename and id!=:id", nativeQuery = true)
	boolean checkchanneltypenameId(String channeltypename, int id);

	@Query(value = "select id,channel_type_name,isactive,if(isactive is true,'Active','Deactive') as statusdisplay,if(mso_id is null,0,mso_id) as mso_id,created_date,updated_date from channel_type_master where isactive=true order by id desc", nativeQuery = true)
	List<ChannelTypeMaster> getallactivelist();

	@Modifying
	@Transactional
	@Query(value = "update channel_type_master set isactive=:isactive,updated_date=now(),mso_id=0 where id=:id", nativeQuery = true)
	void updatechanneltype(boolean isactive, int id);

	@Query(value = "select id,channel_type_name,isactive,if(isactive is true,'Active','Deactive') as statusdisplay,if(mso_id is null,0,mso_id) as mso_id,created_date,updated_date from channel_type_master order by id desc", nativeQuery = true)
	List<ChannelTypeMaster> getall();

	@Query(value = "select count(*) as count from channel_type_master where id=:id", nativeQuery = true)
	int getcountbyId(int id);

}
