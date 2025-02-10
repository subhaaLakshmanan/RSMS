package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.AddonpackageLog;

import javax.transaction.Transactional;

@Repository
public interface AddonpackageLogRepository extends JpaRepository<AddonpackageLog, Integer> {
	@Query(value = "select id as max_id from addonpackage_log where smartcard=:smartcard and  addon_package_id=:packageid order by id desc limit 1", nativeQuery = true)
	Integer getMaxId(String smartcard, int packageid);

	@Modifying
	@Transactional
	@Query(value = "update addonpackage_log set expiry_date =:expirydate,updated_date=now()  where id = :id", nativeQuery = true)
	int updateExpirydate(String expirydate, int id);
}
