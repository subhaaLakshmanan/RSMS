package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.RepairSmartcard;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
@Repository
public interface RepairSmartcardRepository extends JpaRepository<RepairSmartcard, Integer> {
@Modifying
@Transactional
@Query(value="update repair_smartcard set replaced_smartcard = :replacesmartcard,replaced_box_id = :replaceboxid,updated_date = now() where smartcard =:smartcard and box_id=:boxid",nativeQuery = true)
int update_defective_smartcard(String replacesmartcard,String replaceboxid,String smartcard,String boxid);

@Query(value=" select rs.smartcard,rs.box_id,coalesce(rs.replaced_smartcard,'-') as replaced_smartcard,coalesce(rs.replaced_box_id,'-') as replace_box_id,coalesce(rs.created_date,0) as created_date,coalesce(rs.updated_date,'-') as updated_date,rs.remarks,op.operator_name,coalesce(st.customer_name,'-') as customer_name from repair_smartcard rs join operator op on op.operator_id=rs.operator_id join subscriber_mst st on st.operator_id=rs.operator_id group by rs.id",nativeQuery = true)
List<Map<String, Object>>getAllRepairsmartcardList();

}
