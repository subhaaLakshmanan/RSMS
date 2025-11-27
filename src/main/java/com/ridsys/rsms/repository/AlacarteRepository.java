package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.Alacarte;

import javax.transaction.Transactional;

@Repository
public interface AlacarteRepository extends JpaRepository<Alacarte, Integer> {
	@Query(nativeQuery = true)
	Alacarte getLastAlacarte(String smartcard);

	@Query(value = "select channel_id from alacarte where  smartcard=:smartcard and expiry_date>now()", nativeQuery = true)
	List<Integer> getalacarte_channellist(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update alacarte set expiry_date =:expirydate, is_recuring=:isrecurring where smartcard =:smartcard and channel_id=:channelid", nativeQuery = true)
	Integer updatealacarte(String expirydate, String smartcard, boolean isrecurring, int channelid);

	@Query(value = "select count(id) as count from alacarte where smartcard=:smartcard and channel_id=:channelid", nativeQuery = true)
	Integer alacartUsed(String smartcard, String channelid);

	@Query(value = "select count(id) as count from alacarte where smartcard=:smartcard and channel_id=:channelid and expiry_date<now()", nativeQuery = true)
	Integer alacarteExpired(String smartcard, String channelid);

	@Query(value = "select pm.cas_product_id as casproductid from alacarte as a join pacakge_master pm on pm.reference_id=a.channel_id where a.smartcard=:smartcard and a.expiry_date>now() and pm.type=3 and pm.cas_type=:castype", nativeQuery = true)
	List<Integer> getAlacarteActiveProductList(String smartcard, int castype);

	@Query(value = "select a.expiry_date as expirydate from alacarte as a join channel c on c.channel_id=a.channel_id where a.smartcard=:smartcard and a.channel_id=:packageid", nativeQuery = true)
	String getExpiryDateOfAlacarte(String smartcard, int packageid);

	@Modifying
	@Transactional
	@Query(value = "update alacarte set is_recuring =:isrecuring where smartcard =:smartcard and expiry_date >now()", nativeQuery = true)
	Integer UpdateIsrecuringAlacarte(String smartcard, boolean isrecuring);

	@Query(value = "SELECT COUNT(a.id) AS count  FROM alacarte a JOIN package_master pm ON a.channel_id = pm.reference_id WHERE pm.id = :productid  AND a.smartcard = :smartcard AND a.expiry_date > NOW()", nativeQuery = true)
	Integer checkAlacarteExpiryStatus(String smartcard, int productid);

	@Query(value = "SELECT COUNT(id) AS count FROM alacarte WHERE smartcard = :smartcard AND find_in_set(channel_id,:productid) AND expiry_date > NOW()", nativeQuery = true)
	Integer checkAlacarteExpiry(String smartcard, String productid);

	@Query(value = "select*from alacarte where smartcard =:smartcard and channel_id=:channelid", nativeQuery = true)
	Alacarte getAlacarte(String smartcard, int channelid);

	@Query(value = "select count(id)as count from alacarte where smartcard=:smartcard and expiry_date > now()", nativeQuery = true)
	Integer getActivealacarteCountbysmartcard(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update alacarte set smartcard =:newsmartcard where smartcard=:oldsmartcard and expiry_date>now()", nativeQuery = true)
	Integer replace_smartcard(String newsmartcard, String oldsmartcard);
	
	
}
