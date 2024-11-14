package com.ridsys.rsms.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.Master;

@Repository
public interface MasterRepository extends JpaRepository<Master, String> {
	@Query(nativeQuery = true)
	Master findByCastype(int castype);

	@Query(value = "select*from master limit 1", nativeQuery = true)
	Master getmaster();

	@Modifying
	@Transactional
	@Query(value = "update master set server_ip=:serverip,server_port=:serverport,smartcard_length=:smartcardlength,box_length=:boxlength where castype=:castype", nativeQuery = true)
	Integer UpdateMaster(String serverip, String serverport, int boxlength, int smartcardlength, int castype);
}
