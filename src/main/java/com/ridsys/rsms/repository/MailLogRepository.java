package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.MailHistoryReportDTO;
import com.ridsys.rsms.models.MailLog;

@Repository
public interface MailLogRepository extends JpaRepository<MailLog, Integer> {
	@Query(value = "select id as  mail_id from mail_log order by id desc limit 1", nativeQuery = true)
	Integer getMaxId();

	@Query(nativeQuery = true)
	List<MailLog> getLastTenList();

	@Query(nativeQuery = true)
	MailLog getById(Long id);

	@Query(value = "select*from mail_log where id=:id", nativeQuery = true)
	MailLog getMail(Long id);
	
	@Query(nativeQuery = true)
	List<MailHistoryReportDTO> getMailHistoryByFromdateTodate(String fromdate,String todate);
}
