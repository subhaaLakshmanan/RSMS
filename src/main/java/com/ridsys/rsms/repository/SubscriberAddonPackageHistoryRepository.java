package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AddonPackageSubscriptionDTO;
import com.ridsys.rsms.DTO.SubscriberPackHistoryDTO;
import com.ridsys.rsms.models.SubscriberAddonPackageHistory;

@Repository
public interface SubscriberAddonPackageHistoryRepository extends JpaRepository<SubscriberAddonPackageHistory, Integer> {

	@Query(nativeQuery = true)
	List<AddonPackageSubscriptionDTO> getAsondateAllOperatorActiveAddonpackageSubscriptionReport(String date);

	@Query(nativeQuery = true)
	List<AddonPackageSubscriptionDTO> getAsondateOperatorwiseActiveAddonpackageSubscriptionReport(String date,
			int operatorid);

	@Query(nativeQuery = true)
	List<AddonPackageSubscriptionDTO> getAsondateAllOperatorDeactiveAddonpackageSubscriptionReport(String date);

	@Query(nativeQuery = true)
	List<AddonPackageSubscriptionDTO> getAsondateOperatorwiseDeactiveAddonpackageSubscriptionReport(String date,
			int operatorid);

	@Query(value = "select count(smartcard) as c from subscriber_addonpackage_history where id in (select max(id) from subscriber_addonpackage_history where substring(prev_date,1,10)<=:tdate  group by smartcard,addon_new_package_id) and addon_new_package_id=:id  and substring(prev_date,1,10)<=:tdate  and castype=:castype  and substring(updated_date,1,10)>=:tdate", nativeQuery = true)

	int getAddOnPackageCount(int id, String tdate, int castype);
}
