package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.PackageLog;

import javax.transaction.Transactional;

@Repository
public interface PackageLogRepository extends JpaRepository<PackageLog, Integer> {
	@Query(value = "select max(id) as max_id from package_log where smartcard=:smartcard", nativeQuery = true)
	Integer getMaxId(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update package_log set expiry_date =:expirydate,updated_date=now() where id=:id", nativeQuery = true)
	Integer updatepackexpirydate(String expirydate, int id);
	
	@Query(value="select*from package_log where id=:id",nativeQuery = true)
	PackageLog getId(int id);
	
	@Modifying
	@Transactional
	@Query(value = "update package_log set smartcard =:newsmartcard where smartcard=:oldsmartcard order by id desc limit 1", nativeQuery = true)
	Integer replace_smartcard(String oldsmartcard,String newsmartcard);
}
