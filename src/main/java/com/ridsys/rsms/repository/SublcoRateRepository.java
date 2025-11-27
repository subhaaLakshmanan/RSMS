package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SubLcoRate;

@Repository
public interface SublcoRateRepository extends JpaRepository<SubLcoRate, Integer> {
	@Query(value = "SELECT COUNT(id) FROM sublco_rate WHERE operator_id = :operatorid AND retailer_id = :retailerId AND package_id = :packageid", nativeQuery = true)
	Integer getSubLcoPackCount(@Param("operatorid") int operatorid, @Param("retailerId") int retailerId,
			@Param("packageid") int packageid);

	@Query(value = "select round((sum(sublco_rate/30))* :days,2) as lcoamount from sublco_rate where operator_id=:opid and retailer_id=:retailerId and package_id=:packid", nativeQuery = true)
	double getsublcorateDedecttoLco(@Param("opid") int opid, @Param("retailerId") int retailerId,
			@Param("packid") int packid, @Param("days") int days);

	@Query(value = "select * from sublco_rate where operator_id=:operatorid and retailer_id=:retailerId and package_id=:packageid", nativeQuery = true)
	SubLcoRate getSubLcoRate(@Param("operatorid") int operatorid, @Param("retailerId") int retailerId,
			@Param("packageid") int packageid);
}
