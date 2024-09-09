package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SubscriberPackageHistory;
@Repository
public interface SubscriberPackageHistoryRepository extends JpaRepository<SubscriberPackageHistory, Integer>{

}
