package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.MessageHistory;

import jakarta.transaction.Transactional;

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
	
	@Query(value="SELECT id,IF(msg_content IS NOT NULL AND LENGTH(msg_content) > 0, msg_content, 'N/A') AS msg_content,sent_date,intend_id,intend_to,uid,force_msg,delete_msg, scroll_msg,language_type,castype,bg_color,delete_date,duration,font_color,font_size,is_resend,mso_id,position,repeat_for,service_id,time_gap,transaparancy FROM  message_history WHERE intend_id = :intendid AND force_msg = TRUE ORDER BY id DESC LIMIT 1",nativeQuery = true)
	MessageHistory getByForceactivelastrecord(String intendid);
}
