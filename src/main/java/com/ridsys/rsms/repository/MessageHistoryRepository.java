package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.MessageHistoryReporDTO;
import com.ridsys.rsms.models.MessageHistory;

import javax.transaction.Transactional;

@Repository
public interface MessageHistoryRepository extends JpaRepository<MessageHistory, Integer> {
	@Query(value = "select max(id) as id from message_history", nativeQuery = true)
	int getMaxId();

	@Query(value = "select*from message_history where id=:id", nativeQuery = true)
	MessageHistory getMessage(int id);

	@Modifying
	@Transactional
	@Query(value = "update message_history set delete_msg=1,delete_date=now() where castype =:castype", nativeQuery = true)
	int updateMessageBycastype(int castype);

	@Modifying
	@Transactional
	@Query(value = "update message_history set delete_msg=1,delete_date=now() where castype =:castype and intend_id = :intendid and intend_to =:intendto", nativeQuery = true)
	int updateForceMessage(String intendid, String intendto, int castype);

	@Modifying
	@Transactional
	@Query(value = "  update message_history set force_msg =:force,delete_msg=:delete,delete_date=now() where id =:id", nativeQuery = true)
	int updateMessageHistory(boolean force, boolean delete, int id);

	@Query(nativeQuery = true)
	List<MessageHistory> getLastTenList();

	@Query(nativeQuery = true)
	MessageHistory getById(int id);
	
	@Query(nativeQuery = true)
	MessageHistory getByForceactivelastrecord(String intendid);
	
	@Query(nativeQuery = true)
	List<MessageHistoryReporDTO> getMessageHistoryByFromdateTodate(String fromdate,String todate);
}
