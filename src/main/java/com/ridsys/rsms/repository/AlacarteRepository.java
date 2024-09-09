package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.Alacarte;

import jakarta.transaction.Transactional;
@Repository
public interface AlacarteRepository extends JpaRepository<Alacarte, Integer>{
@Query(value="select channel_id,id,smartcard from alacarte where smartcard=:smartcard order by id desc limit 1",nativeQuery = true)
Alacarte getLastAlacarte(String smartcard);
@Query(value="select channel_id from alacarte where  smartcard=:smartcard and expiry_date>now()",nativeQuery = true)
List<Integer> getalacarte_channellist(String smartcard);
@Modifying
@Transactional
@Query(value="update alacarte set expiry_date =:expirydate, is_recuring=:isrecurring where smartcard =:smartcard and channel_id=:channelid",nativeQuery = true)
int updatealacarte(String expirydate,String smartcard,boolean isrecurring);
@Query(value="select count(id) as count from alacarte where smartcard=:smartcard and channel_id=:channelid",nativeQuery = true)
int alacartUsed(String smartcard,String channelid);
}
