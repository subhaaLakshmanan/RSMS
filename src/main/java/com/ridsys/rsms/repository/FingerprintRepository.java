package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.FingerprintHistoryReportDTO;
import com.ridsys.rsms.models.Fingerprint;

@Repository
public interface FingerprintRepository extends JpaRepository<Fingerprint, Integer> {
	@Query(value = "select * from finger_print_log order by id desc limit 1", nativeQuery = true)
	Fingerprint getLastId();

	@Query(value = "select * from finger_print_log where is_resend=:isresend order by id desc limit 10", nativeQuery = true)
	List<Fingerprint> getlasttenrecord(boolean isresend);
	
	@Query(nativeQuery = true)
	List<FingerprintHistoryReportDTO> getFingerprintReportByFromdateTodate(String fromdate,String todate);
}
