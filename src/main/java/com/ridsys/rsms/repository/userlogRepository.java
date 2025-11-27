package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.SubscriberRechargeLogDTO;
import com.ridsys.rsms.models.userlog;

@Repository
public interface userlogRepository extends JpaRepository<userlog, Integer> {
	@Query(nativeQuery = true)
	List<userlog> getUserlistId(int userid);

	@Query(value="select id from user where mobile_no= :mobileno",nativeQuery = true)
	int getidByMobileNoByUser(String mobileno);
}
