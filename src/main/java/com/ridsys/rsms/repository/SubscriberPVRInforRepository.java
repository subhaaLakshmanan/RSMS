package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SubscriberPvrInfo;
@Repository
public interface SubscriberPVRInforRepository extends JpaRepository<SubscriberPvrInfo, Integer> {
@Query(value = "select*from  subscriber_pvr_info where smartcard=:smartcard",nativeQuery = true)
SubscriberPvrInfo getPVRInfo(String smartcard);

}
