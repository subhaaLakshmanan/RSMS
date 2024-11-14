package com.ridsys.rsms.repository;

import java.util.List;

import javax.persistence.Transient;
import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.LocalProductDTO;
import com.ridsys.rsms.models.LocalProduct;

@Repository
public interface LocalProductRepository extends JpaRepository<LocalProduct, Integer> {
	@Query(nativeQuery = true)
	List<LocalProductDTO> getAllLocalProduct();
	
	@Query(value="select count(*) as count from local_product where channel_name=:channelname",nativeQuery = true)
	Integer getCountByChannelname(String channelname);
	
	@Query(value="select max(channel_id) as id from local_product",nativeQuery = true)
	Integer getMaxId();
	
	@Modifying
	@Transactional
	@Query(value="update local_product set logo=:logo where channel_id=:id",nativeQuery = true)
	Integer Updatelogo(String logo,int id);
	
	@Query(value="select count(*) as count from local_product where channel_name=:channelname and channel_id!=:id",nativeQuery = true)
	Integer getCountByChannelnameAndId(String channelname,int id);
	
	@Query(nativeQuery = true)
	LocalProduct getLocalProductByChannelid(int id);
}
