package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SubLcoRate;

@Repository
public interface SubLcoRateRepository extends JpaRepository<SubLcoRate, Integer> {
	@Query(value = "select count(id) as count from sublco_rate where operator_id=:operatorid and retailer_id=:retailerid and package_id=:packageid", nativeQuery = true)
	Integer getSubLcoPackcount(int operatorid, int retailerid, int packageid);

//	@Query(value = "select count(id) as count from sublco_rate where operator_id=:opid and retailer_id=:retailerid and package_id=:packageid", nativeQuery = true)
//	int getsublcoPackCount(int opid, int retailerid, int packageid);

	@Query(value = "select round((sum(sublco_rate/30))* :days,2) as lcoamount from sublco_rate where operator_id=:opid and retailer_id=:retailerid and package_id=:packid", nativeQuery = true)
	double getsublcorateDedecttoLco(int opid, int retailerid, int packid, int days);

}
