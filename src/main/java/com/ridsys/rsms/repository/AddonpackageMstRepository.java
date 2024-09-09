package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.AddonpackageMst;

import jakarta.transaction.Transactional;
@Repository
public interface AddonpackageMstRepository extends JpaRepository<AddonpackageMst, Integer>{
@Query(value="select * from addonpackage_mst where smartcard=:smartcard order by id desc limit 1",nativeQuery = true)
AddonpackageMst getBySmartcard(String smartcard);
@Modifying
@Transactional
@Query(value="update addonpackage_mst set expiry_date =:expirydate ,is_recuring=:isrecurring where smartcard=:smartcard and package_id =:packageid",nativeQuery = true)
int update_Expirydate(String smartcard,String expirydate,boolean isrecurring,int packageid);
@Query(value="select count(id)  as count from addonpackage_mst where smartcard=:smartcard and package_id=:packageid and is_active=true",nativeQuery = true)
int get_count_smartcard_packid(String smartcard,int packageid);
@Query(value="select * from addonpackage_mst where smartcard=:smartcard and package_id=:packageid and is_active=true",nativeQuery = true)
AddonpackageMst getBySubId_PackageId(String smartcard,int packageid);
}
