package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.Log;
@Repository
public interface LogRepository extends JpaRepository<Log, Integer>{

	@Query(value="select*from log where date(log_date) between :fromdate and :todate",nativeQuery = true)
	List<Map<String, Object>>getLogDetailsByFrTodate(String fromdate,String todate);
}
