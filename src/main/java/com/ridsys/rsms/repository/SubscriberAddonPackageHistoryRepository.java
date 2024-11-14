package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SubscriberAddonPackageHistory;
@Repository
public interface SubscriberAddonPackageHistoryRepository extends JpaRepository<SubscriberAddonPackageHistory, Integer>{

}
