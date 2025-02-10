package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.ScrollHistoryReportDTO;
import com.ridsys.rsms.models.ScrollVersion;

import javax.transaction.Transactional;

@Repository
public interface ScrollVersionRepository extends JpaRepository<ScrollVersion, Integer> {
	@Query(value = "select max(id) as id from scroll_version", nativeQuery = true)
	Integer getmaxId();

	@Query(nativeQuery = true)
	List<ScrollVersion> getLastTenListScroll();

	@Query(value = "select*from scroll_version where id=:id", nativeQuery = true)
	ScrollVersion getScrolldetails(int id);

	@Query(nativeQuery = true)
	ScrollVersion getById(int id);

	@Modifying
	@Transactional
	@Query(value = "update scroll_version set is_delete=1,updated_date=now() where id =:id", nativeQuery = true)
	int updatekvcasScroll(int id);

	@Modifying
	@Transactional
	@Query(value = "update scroll_version set is_force=true,is_delete=1,updated_date=now() where id =:id", nativeQuery = true)
	int updateforceScroll(int id);
	
	@Query(nativeQuery = true)
	List<ScrollHistoryReportDTO> getScrollHistoryReportByFromdateTodate(String fromdate,String todate);
	
}
