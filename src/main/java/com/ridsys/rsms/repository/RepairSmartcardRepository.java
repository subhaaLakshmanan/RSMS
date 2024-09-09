package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.RepairSmartcard;

import jakarta.transaction.Transactional;
@Repository
public interface RepairSmartcardRepository extends JpaRepository<RepairSmartcard, Integer> {
@Modifying
@Transactional
@Query(value="update repair_smartcard set replaced_smartcard = :replacesmartcard,replaced_box_id = :replaceboxid,updated_date = now() where smartcard =:smartcard and box_id=:boxid",nativeQuery = true)
int update_defective_smartcard(String replacesmartcard,String replaceboxid,String smartcard,String boxid);
}
