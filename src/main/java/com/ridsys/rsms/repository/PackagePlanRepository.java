package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.PackagePlan;

@Repository
public interface PackagePlanRepository extends JpaRepository<PackagePlan, Integer> {
	@Query(value = "select * from package_plan where id=:id", nativeQuery = true)
	PackagePlan getPackagePlan(int id);

	@Query(value = "select*from package_plan where isactive=true order by days", nativeQuery = true)
	List<PackagePlan> getActivePackagePlanList();
	
	@Query(value = "select * from package_plan where days=:days", nativeQuery = true)
	PackagePlan getPackagePlanByDays(int days);
}
