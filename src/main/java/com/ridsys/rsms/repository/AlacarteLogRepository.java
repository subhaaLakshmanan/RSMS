package com.ridsys.rsms.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.AlacarteLog;

@Repository
public interface AlacarteLogRepository extends JpaRepository<AlacarteLog, Integer> {
	@Query(value = "select max(id) as max_id from alacarte_log where product_id=:productid and smartcard=:smartcard", nativeQuery = true)
	Integer getsmartcard_alacrate_max_id(String smartcard, int productid);

	@Modifying
	@Transactional
	@Query(value = "update alacarte_log set expiry_date = :expirydate,updated_date=now() where id =:id  and smartcard = :smartcard and product_id=:productid", nativeQuery = true)
	int alacarte_log_update(String expirydate, String smartcard, int id, int productid);
	
	@Query(value = "select*from alacarte_log where id =:id", nativeQuery = true)
	AlacarteLog getAlacartelog(int id);
	
	@Modifying
	@Transactional
	@Query(value = "update alacarte_log set smartcard =:newsmartcard where smartcard=:oldsmartcard and channel_id=:channelid and expiry_date>now() order by id desc limit 1", nativeQuery = true)
	int replace_smartcard(String newsmartcard, String oldsmartcard, int channelid);
	
}
