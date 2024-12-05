package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.DistributorRechargeLog;
@Repository
public interface DistributorRechargeLogRepository extends JpaRepository<DistributorRechargeLog, Integer>{
@Query(value="select * from distributorrechargelog where distributorid=:distributorid and operatorid=:opid and smartcard=:smartcard and packageid=:packid order by id desc limit 1",nativeQuery = true)
DistributorRechargeLog getBySmartcardPackIdOpIdDisId(String smartcard,int opid,int packid,int distributorid);
}
