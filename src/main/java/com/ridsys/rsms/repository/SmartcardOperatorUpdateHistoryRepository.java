package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SmartcardOperatorUpdateHistory;
@Repository
public interface SmartcardOperatorUpdateHistoryRepository extends JpaRepository<SmartcardOperatorUpdateHistory, Integer>{

	@Query(nativeQuery = true,value = "SELECT soh.smartcard,sm_new.customer_name AS newcustomername,op_old.operator_name AS oldoperatorname,op_new.operator_name AS newoperatorname,sm_old.customer_name AS oldcustomername,soh.old_operator_id,soh.new_operator_id,date_format(soh.updated_date,'%d-%m-%Y %H:%m:%s') AS logdate FROM smartcard_operator_update_history soh JOIN subscriber_mst sm_new ON soh.sub_id = sm_new.id JOIN operator op_old ON soh.old_operator_id = op_old.operator_id JOIN operator op_new ON soh.new_operator_id = op_new.operator_id JOIN subscriber_mst sm_old ON soh.old_sub_id = sm_old.id where soh.old_operator_id=:operatorid order by soh.id desc")
	List<Map<String, Object>> getLcoTrasferDetailsByOpid(int operatorid);
	
	@Query(nativeQuery = true,value = "SELECT soh.smartcard,sm_new.customer_name AS newcustomername,op_old.operator_name AS oldoperatorname,op_new.operator_name AS newoperatorname,sm_old.customer_name AS oldcustomername,soh.old_operator_id,soh.new_operator_id,date_format(soh.updated_date,'%d-%m-%Y %H:%m:%s') AS logdate FROM smartcard_operator_update_history soh JOIN subscriber_mst sm_new ON soh.sub_id = sm_new.id JOIN operator op_old ON soh.old_operator_id = op_old.operator_id JOIN operator op_new ON soh.new_operator_id = op_new.operator_id JOIN subscriber_mst sm_old ON soh.old_sub_id = sm_old.id where soh.smartcard=:smartcard order by soh.id desc")
	List<Map<String, Object>> getLcoTrasferDetailsBySmartcard(String smartcard);
	
	@Query(nativeQuery = true,value = "SELECT soh.smartcard,sm_new.customer_name AS newcustomername,op_old.operator_name AS oldoperatorname,op_new.operator_name AS newoperatorname,sm_old.customer_name AS oldcustomername,soh.old_operator_id,soh.new_operator_id,date_format(soh.updated_date,'%d-%m-%Y %H:%m:%s') AS logdate FROM smartcard_operator_update_history soh JOIN subscriber_mst sm_new ON soh.sub_id = sm_new.id JOIN operator op_old ON soh.old_operator_id = op_old.operator_id JOIN operator op_new ON soh.new_operator_id = op_new.operator_id JOIN subscriber_mst sm_old ON soh.old_sub_id = sm_old.id where soh.updated_date>=:fromdate and soh.updated_date<=:todate order by soh.id desc")
	List<Map<String, Object>> getLcoTrasferDetailsByFromdateTodate(String fromdate,String todate);
	
	@Query(nativeQuery = true,value = "SELECT soh.smartcard,sm_new.customer_name AS newcustomername,op_old.operator_name AS oldoperatorname,op_new.operator_name AS newoperatorname,sm_old.customer_name AS oldcustomername,soh.old_operator_id,soh.new_operator_id,date_format(soh.updated_date,'%d-%m-%Y %H:%m:%s') AS logdate FROM smartcard_operator_update_history soh JOIN subscriber_mst sm_new ON soh.sub_id = sm_new.id JOIN operator op_old ON soh.old_operator_id = op_old.operator_id JOIN operator op_new ON soh.new_operator_id = op_new.operator_id JOIN subscriber_mst sm_old ON soh.old_sub_id = sm_old.id where soh.updated_date>=:fromdate and soh.updated_date<=:todate and soh.old_operator_id=:operatorid order by soh.id desc")
	List<Map<String, Object>> getLcoTrasferDetailsByFromdateTodateOpid(String fromdate,String todate,int operatorid);
	
	@Query(nativeQuery = true,value = "SELECT soh.smartcard,sm_new.customer_name AS newcustomername,op_old.operator_name AS oldoperatorname,op_new.operator_name AS newoperatorname,sm_old.customer_name AS oldcustomername,soh.old_operator_id,soh.new_operator_id,date_format(soh.updated_date,'%d-%m-%Y %H:%m:%s') AS logdate FROM smartcard_operator_update_history soh JOIN subscriber_mst sm_new ON soh.sub_id = sm_new.id JOIN operator op_old ON soh.old_operator_id = op_old.operator_id JOIN operator op_new ON soh.new_operator_id = op_new.operator_id JOIN subscriber_mst sm_old ON soh.old_sub_id = sm_old.id where soh.smartcard=:smartcard and soh.old_operator_id=:operatorid order by soh.id desc")
	List<Map<String, Object>> getLcoTrasferDetailsBySmartcardOpid(String smartcard,int operatorid);
}
