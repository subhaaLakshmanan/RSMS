package com.ridsys.rsms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.DistributorDetails;
import com.ridsys.rsms.models.DistributorRechargeLog;
@Repository
public interface DistributorRechargeLogRepository extends JpaRepository<DistributorRechargeLog, Integer>{
@Query(value="select * from distributorrechargelog where distributorid=:distributorid and operatorid=:opid and smartcard=:smartcard and packageid=:packid order by id desc limit 1",nativeQuery = true)
DistributorRechargeLog getBySmartcardPackIdOpIdDisId(String smartcard,int opid,int packid,int distributorid);

@Query(nativeQuery = true)
DistributorDetails getDistributorDetails(String smartcard,int packageid,String date,String expirydate,int days);


@Query(nativeQuery = true)
DistributorDetails getDistributorDetails(String smartcard,int packageid,String date,String expirydate,int days,int transactiongrouptype);

@Query(value="select rl.smartcard,CASE WHEN rl.packageid>0 THEN CONCAT((select product_name from package_master where id=rl.packageid),':',rl.days,'DAYS') ELSE '-' END as remarks ,if(rl.transactionremarks is null ,'-',rl.transactionremarks) as transactionremarks,if(rl.logdate is null,'-',rl.logdate) logdate,CASE WHEN (rl.isrefund=0) THEN round(rl.amount,2) ELSE '0' END as credit,CASE  WHEN (rl.isrefund=1) THEN rl.amount ELSE '0' END as debit ,round(rl.currentbalance,2) as currentbalance ,round(rl.oldbalance,2) as oldbalance,case when length(rl.smartcard)>5 then (select customer_name from subscriber_mst as sm ,subscriber_accounts as sa where sa.sub_id =sm.id and sa.smartcard=rl.smartcard) else '-' end as customername,rl.remarks as remarks1  from distributorrechargelog as rl where rl.distributorid=:distributorid and date(rl.logdate) >=:fromdate and date(rl.logdate)<=:todate",nativeQuery = true)
List<Map<String, Object>>getDistributorRechargeLogByFrTodate(String fromdate,String todate,int distributorid);

@Query(value=" select rl.smartcard,CASE WHEN rl.packageid>0 THEN CONCAT((select product_name from package_master where id=rl.packageid),':',rl.days,'DAYS') ELSE '-' END as remarks ,if(rl.transactionremarks is null ,'-',rl.transactionremarks) as transactionremarks,if(rl.logdate is null,'-',rl.logdate) logdate,CASE WHEN (rl.isrefund=0) THEN round(rl.amount,2) ELSE '0' END as credit,CASE  WHEN (rl.isrefund=1) THEN rl.amount ELSE '0' END as debit ,round(rl.currentbalance,2) as currentbalance ,round(rl.oldbalance,2) as oldbalance,case when length(rl.smartcard)>5 then (select customer_name from subscriber_mst as sm ,subscriber_accounts as sa where sa.sub_id =sm.id and sa.smartcard=rl.smartcard) else '-' end as customername,rl.remarks as remarks1  from distributorrechargelog as rl where rl.operatorid=:operatorid and rl.distributorid=:distributorid and date(rl.logdate) >=:fromdate and date(rl.logdate)<=:todate",nativeQuery = true)
List<Map<String, Object>>getDistributorRechargeLogByFrTodateOpid(String fromdate,String todate,int distributorid,int operatorid);

@Query(value="select coalesce(sum(rl.amount),0) as CREDIT from distributorrechargelog as rl where rl.distributorid=:distributorid  and date(rl.logdate) >=:fromdate and   date(rl.logdate)<=:todate  and isrefund=:status",nativeQuery = true)
BigDecimal getCreditOrDebitAountByFrToDateStatus(int distributorid,String fromdate,String todate,boolean status);


@Query(value="select coalesce(round(currentbalance,2),0) as currentbalance from distributorrechargelog where distributorid=:distributorid and date(logdate)<:fromdate order by id desc limit 1",nativeQuery = true)
BigDecimal getDistributorOpenBalance(int distributorid,String fromdate);

@Query(value="select coalesce(round(currentbalance,2),0) as currentbalance from distributorrechargelog where distributorid=:distributorid and date(logdate)<=:todate order by id desc limit 1",nativeQuery = true)
BigDecimal getDistributorClosingBalance(int distributorid,String todate);

}
