package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.PairHistoryDTO;
import com.ridsys.rsms.models.PairHistory;

import jakarta.transaction.Transactional;

@Repository
public interface PairHistoryRepository extends JpaRepository<PairHistory, Integer> {
	@Query(value = "select count(intend_id) as count from pair_history where intend_id =:id and type=:type", nativeQuery = true)
	Integer getcountByIntendId(String id, int type);

	@Query(value = "select max(id) as id from pair_history", nativeQuery = true)
	Integer getMaxId();
	
	@Query(nativeQuery = true)
	List<PairHistoryDTO>getSmartcardList();
	
	@Query(nativeQuery = true)
	List<PairHistoryDTO>getBoxidList();
	
	@Modifying
	@Transactional
	@Query(value="update pair_history set  status=0 ,updated_date = now() where intend_id=:smartcard and type=:type",nativeQuery = true)
	Integer UpdateSmartcardPair(String smartcard,int type);

}
