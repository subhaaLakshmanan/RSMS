package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.PackageModificationDTO;
import com.ridsys.rsms.models.AddonPackageUpdateHistory;

@Repository
public interface AddonPackageUpdateHistoryRepository extends JpaRepository<AddonPackageUpdateHistory, Integer> {

	@Query(nativeQuery = true)
	List<PackageModificationDTO> getAddonPackageModificationByFromdateTodate(String fromdate, String todate);

}
